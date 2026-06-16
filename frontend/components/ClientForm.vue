<script setup lang="ts">
import type { ClientRequest, RiskLevel } from '~/types/api'

const props = withDefaults(defineProps<{
  initialValue?: ClientRequest
  submitLabel?: string
  busy?: boolean
}>(), {
  submitLabel: 'Save Client',
  busy: false
})

const emit = defineEmits<{
  submit: [payload: ClientRequest]
}>()

const riskLevels: RiskLevel[] = ['CONSERVATIVE', 'MODERATE', 'AGGRESSIVE']

const emptyForm = (): ClientRequest => ({
  firstName: '',
  lastName: '',
  email: '',
  phone: '',
  riskProfile: {
    riskLevel: 'CONSERVATIVE',
    investmentGoal: '',
    timeHorizonYears: 10
  }
})

const form = reactive<ClientRequest>(
  props.initialValue ? structuredClone(props.initialValue) : emptyForm()
)

watch(
  () => props.initialValue,
  (value) => {
    Object.assign(form, value ? structuredClone(value) : emptyForm())
  }
)

const submit = () => {
  emit('submit', {
    firstName: form.firstName.trim(),
    lastName: form.lastName.trim(),
    email: form.email.trim(),
    phone: form.phone.trim(),
    riskProfile: {
      riskLevel: form.riskProfile.riskLevel,
      investmentGoal: form.riskProfile.investmentGoal.trim(),
      timeHorizonYears: Number(form.riskProfile.timeHorizonYears)
    }
  })
}
</script>

<template>
  <form class="form-grid" @submit.prevent="submit">
    <label>
      <span>First Name</span>
      <input v-model="form.firstName" required maxlength="80" />
    </label>

    <label>
      <span>Last Name</span>
      <input v-model="form.lastName" required maxlength="80" />
    </label>

    <label>
      <span>Email</span>
      <input v-model="form.email" type="email" required maxlength="160" />
    </label>

    <label>
      <span>Phone</span>
      <input v-model="form.phone" maxlength="40" />
    </label>

    <label>
      <span>Risk Level</span>
      <select v-model="form.riskProfile.riskLevel" required>
        <option v-for="riskLevel in riskLevels" :key="riskLevel" :value="riskLevel">
          {{ riskLevel }}
        </option>
      </select>
    </label>

    <label>
      <span>Time Horizon</span>
      <input v-model.number="form.riskProfile.timeHorizonYears" type="number" min="1" max="60" required />
    </label>

    <label class="form-grid__wide">
      <span>Investment Goal</span>
      <input v-model="form.riskProfile.investmentGoal" required maxlength="255" />
    </label>

    <div class="form-actions form-grid__wide">
      <button class="button button--primary" type="submit" :disabled="busy">
        {{ busy ? 'Saving...' : submitLabel }}
      </button>
    </div>
  </form>
</template>

