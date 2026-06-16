<script setup lang="ts">
const api = useApi()

const { data: dashboard, pending, error, refresh } = await useAsyncData(
  'dashboard',
  () => api.getDashboard()
)
</script>

<template>
  <div class="page-stack">
    <div class="page-heading">
      <div>
        <p class="eyebrow">Overview</p>
        <h1>Dashboard</h1>
      </div>
      <button class="button button--secondary" type="button" @click="refresh()">
        Refresh
      </button>
    </div>

    <p v-if="pending" class="status-text">Loading dashboard...</p>
    <p v-else-if="error" class="error-text">Unable to load dashboard.</p>
    <DashboardCards v-else-if="dashboard" :dashboard="dashboard" />
  </div>
</template>

