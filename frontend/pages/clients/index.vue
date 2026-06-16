<script setup lang="ts">
import type { ClientRequest } from '~/types/api'

const api = useApi()
const router = useRouter()

const { data: clients, pending, error, refresh } = await useAsyncData(
  'clients',
  () => api.listClients(),
  { default: () => [] }
)

const saving = ref(false)
const saveError = ref('')

const createClient = async (payload: ClientRequest) => {
  saving.value = true
  saveError.value = ''

  try {
    const client = await api.createClient(payload)
    await refresh()
    await router.push(`/clients/${client.id}`)
  } catch {
    saveError.value = 'Unable to create client.'
  } finally {
    saving.value = false
  }
}
</script>

<template>
  <div class="page-stack">
    <div class="page-heading">
      <div>
        <p class="eyebrow">Client Book</p>
        <h1>Clients</h1>
      </div>
      <NuxtLink class="button button--secondary" to="/dashboard">Dashboard</NuxtLink>
    </div>

    <div class="split-layout">
      <section class="section-block">
        <div class="section-heading">
          <h2>Client List</h2>
          <span>{{ clients.length }} records</span>
        </div>

        <p v-if="pending" class="status-text">Loading clients...</p>
        <p v-else-if="error" class="error-text">Unable to load clients.</p>
        <ClientList v-else :clients="clients" />
      </section>

      <section class="section-block">
        <div class="section-heading">
          <h2>New Client</h2>
        </div>

        <p v-if="saveError" class="error-text">{{ saveError }}</p>
        <ClientForm submit-label="Create Client" :busy="saving" @submit="createClient" />
      </section>
    </div>
  </div>
</template>

