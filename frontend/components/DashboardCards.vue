<script setup lang="ts">
import type { Dashboard, RiskLevel } from '~/types/api'

const props = defineProps<{
  dashboard: Dashboard
}>()

const riskLabels: Record<RiskLevel, string> = {
  CONSERVATIVE: 'Conservative',
  MODERATE: 'Moderate',
  AGGRESSIVE: 'Aggressive'
}

const formatter = new Intl.NumberFormat('en-MY', {
  style: 'currency',
  currency: 'MYR',
  maximumFractionDigits: 0
})
</script>

<template>
  <section class="dashboard-grid" aria-label="Portfolio dashboard">
    <article class="metric-card">
      <span class="metric-card__label">Total Clients</span>
      <strong>{{ dashboard.totalClients }}</strong>
    </article>

    <article class="metric-card">
      <span class="metric-card__label">Portfolio Total Value</span>
      <strong>{{ formatter.format(dashboard.totalPortfolioValue) }}</strong>
    </article>

    <article class="metric-card metric-card--wide">
      <span class="metric-card__label">Risk Summary</span>
      <div class="risk-bars">
        <div
          v-for="(count, riskLevel) in props.dashboard.riskProfileSummary"
          :key="riskLevel"
          class="risk-bars__row"
        >
          <span>{{ riskLabels[riskLevel as RiskLevel] }}</span>
          <div class="risk-bars__track">
            <div
              class="risk-bars__fill"
              :class="`risk-bars__fill--${String(riskLevel).toLowerCase()}`"
              :style="{ width: `${dashboard.totalClients ? (count / dashboard.totalClients) * 100 : 0}%` }"
            />
          </div>
          <strong>{{ count }}</strong>
        </div>
      </div>
    </article>
  </section>
</template>

