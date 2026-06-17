<script setup lang="ts">
import type { Holding, HoldingRequest, ProductType } from '~/types/api'

withDefaults(defineProps<{
  holdings: Holding[]
  busy?: boolean
}>(), {
  busy: false
})

const emit = defineEmits<{
  add: [payload: HoldingRequest]
  delete: [holdingId: number]
}>()

const productTypes: ProductType[] = ['FUND', 'ETF', 'STOCK', 'BOND', 'INSURANCE', 'CASH']

const form = reactive<HoldingRequest>({
  productName: '',
  productType: 'FUND',
  marketValue: 0,
  allocationPercentage: 0
})

const formatter = new Intl.NumberFormat('en-MY', {
  style: 'currency',
  currency: 'MYR',
  maximumFractionDigits: 0
})

const addHolding = () => {
  emit('add', {
    productName: form.productName.trim(),
    productType: form.productType,
    marketValue: Number(form.marketValue),
    allocationPercentage: Number(form.allocationPercentage)
  })

  form.productName = ''
  form.productType = 'FUND'
  form.marketValue = 0
  form.allocationPercentage = 0
}

const deleteHolding = (holdingId: number) => {
  emit('delete', holdingId)
}
</script>

<template>
  <section class="section-block">
    <div class="section-heading">
      <h2>Portfolio Holdings</h2>
    </div>

    <div class="table-wrap">
      <table class="data-table">
        <thead>
          <tr>
            <th>Product</th>
            <th>Type</th>
            <th class="align-right">Market Value</th>
            <th class="align-right">Allocation</th>
            <th class="align-right">Action</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="holding in holdings" :key="holding.id">
            <td>{{ holding.productName }}</td>
            <td>{{ holding.productType }}</td>
            <td class="align-right">{{ formatter.format(holding.marketValue) }}</td>
            <td class="align-right">{{ holding.allocationPercentage }}%</td>
            <td class="btn--danger align-right">
              <button type="button" :disabled="busy" @click="deleteHolding(holding.id)">
                Delete
              </button>
            </td>
          </tr>
          <tr v-if="holdings.length === 0">
            <td colspan="5" class="empty-cell">No holdings yet</td>
          </tr>
        </tbody>
      </table>
    </div>

    <form class="inline-form" @submit.prevent="addHolding">
      <input v-model="form.productName" required maxlength="160" placeholder="Product name" />
      <select v-model="form.productType" required>
        <option v-for="productType in productTypes" :key="productType" :value="productType">
          {{ productType }}
        </option>
      </select>
      <input v-model.number="form.marketValue" required min="0.01" step="0.01" type="number" placeholder="Market value" />
      <input v-model.number="form.allocationPercentage" required min="0" max="100" step="0.01" type="number" placeholder="Allocation %" />
      <button class="button button--secondary" type="submit" :disabled="busy">
        Add Holding
      </button>
    </form>
  </section>
</template>
