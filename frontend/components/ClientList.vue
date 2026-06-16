<script setup lang="ts">
import type { ClientSummary, RiskLevel } from '~/types/api'

defineProps<{
  clients: ClientSummary[]
}>()

const formatter = new Intl.NumberFormat('en-MY', {
  style: 'currency',
  currency: 'MYR',
  maximumFractionDigits: 0
})

const riskLabel = (riskLevel: RiskLevel) =>
  riskLevel.charAt(0) + riskLevel.slice(1).toLowerCase()
</script>

<template>
  <div class="table-wrap">
    <table class="data-table">
      <thead>
        <tr>
          <th>Client</th>
          <th>Email</th>
          <th>Phone No</th>
          <th>Risk</th>
          <th class="align-right">Portfolio</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="client in clients" :key="client.id">
          <td>
            <NuxtLink class="table-link" :to="`/clients/${client.id}`">
              {{ client.firstName }} {{ client.lastName }}
            </NuxtLink>
          </td>
          <td>{{ client.email }}</td>
          <td>{{ client.phone }}</td>
          <td>
            <span class="risk-pill" :class="`risk-pill--${client.riskLevel.toLowerCase()}`">
              {{ riskLabel(client.riskLevel) }}
            </span>
          </td>
          <td class="align-right">{{ formatter.format(client.totalPortfolioValue) }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

