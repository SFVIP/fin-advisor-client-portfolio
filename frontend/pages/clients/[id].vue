<script setup lang="ts">
import type { ClientDetail, ClientRequest, HoldingRequest } from '~/types/api'

const route = useRoute()
const api = useApi()

const clientId = computed(() => Number(route.params.id))

const { data: client, pending, error } = await useAsyncData<ClientDetail>(
  `client-${clientId.value}`,
  () => api.getClient(clientId.value)
)

const savingClient = ref(false)
const savingHolding = ref(false)
const deletingHolding = ref(false)
const savingNote = ref(false)
const deletingNote = ref(false)
const saveError = ref('')

const editableClient = computed<ClientRequest | undefined>(() => {
  if (!client.value) {
    return undefined
  }

  return {
    firstName: client.value.firstName,
    lastName: client.value.lastName,
    email: client.value.email,
    phone: client.value.phone,
    riskProfile: {
      riskLevel: client.value.riskProfile.riskLevel,
      investmentGoal: client.value.riskProfile.investmentGoal,
      timeHorizonYears: client.value.riskProfile.timeHorizonYears
    }
  }
})

const formatter = new Intl.NumberFormat('en-MY', {
  style: 'currency',
  currency: 'MYR',
  maximumFractionDigits: 0
})

const reloadClient = async () => {
  client.value = await api.getClient(clientId.value)
}

const updateClient = async (payload: ClientRequest) => {
  savingClient.value = true
  saveError.value = ''

  try {
    await api.updateClient(clientId.value, payload)
    await reloadClient()
  } catch {
    saveError.value = 'Unable to update client.'
  } finally {
    savingClient.value = false
  }
}

const addHolding = async (payload: HoldingRequest) => {
  savingHolding.value = true
  saveError.value = ''

  try {
    await api.addHolding(clientId.value, payload)
    await reloadClient()
  } catch {
    saveError.value = 'Unable to add holding.'
  } finally {
    savingHolding.value = false
  }
}

const deleteHolding = async (holdingId: number) => {
  if (confirm("Are you sure you want to delete this holding?")) {
    deletingHolding.value = true
    saveError.value = ''

    try {
      await api.deleteHolding(clientId.value, holdingId)
      await reloadClient()
    } catch {
      saveError.value = 'Unable to delete holding.'
    } finally {
      deletingHolding.value = false
    }
  }
}

const addNote = async (content: string) => {
  savingNote.value = true
  saveError.value = ''

  try {
    await api.addNote(clientId.value, content)
    await reloadClient()
  } catch {
    saveError.value = 'Unable to add note.'
  } finally {
    savingNote.value = false
  }
}

const deleteNote = async (noteId: number) => {
  if (confirm("Are you sure you want to delete this note?")) {
    deletingNote.value = true;
    saveError.value = ''
    
    try {
      await api.deleteNote(clientId.value, noteId)
      await await reloadClient()
    } catch {
      saveError.value = 'Unable to delete note.'
    } finally {
      savingNote.value = false
    }
  }
}
</script>

<template>
  <div class="page-stack">
    <div class="page-heading">
      <div>
        <p class="eyebrow">Client Detail</p>
        <h1 v-if="client">{{ client.firstName }} {{ client.lastName }}</h1>
        <h1 v-else>Client</h1>
      </div>
      <NuxtLink class="button button--secondary" to="/clients">Back to Clients</NuxtLink>
    </div>

    <p v-if="pending" class="status-text">Loading client...</p>
    <p v-else-if="error" class="error-text">Unable to load client.</p>

    <template v-else-if="client">
      <section class="summary-strip" aria-label="Client summary">
        <div>
          <span>Email</span>
          <strong>{{ client.email }}</strong>
        </div>
        <div>
          <span>Phone No</span>
          <strong>{{ client.phone }}</strong>
        </div>
        <div>
          <span>Risk Level</span>
          <strong>{{ client.riskProfile.riskLevel }}</strong>
        </div>
        <div>
          <span>Portfolio Value</span>
          <strong>{{ formatter.format(client.totalPortfolioValue) }}</strong>
        </div>
      </section>

      <p v-if="saveError" class="error-text">{{ saveError }}</p>

      <div class="detail-grid">
        <section class="section-block">
          <div class="section-heading">
            <h2>Profile</h2>
          </div>
          <ClientForm
            v-if="editableClient"
            :initial-value="editableClient"
            submit-label="Update Client"
            :busy="savingClient"
            @submit="updateClient"
          />
        </section>

        <AdvisorNotes
          :notes="client.latestNotes"
          :busy="savingNote"
          @add="addNote"
          @delete="deleteNote"
        />
      </div>

      <PortfolioTable
        :holdings="client.holdings"
        :busy="savingHolding || deletingHolding"
        @add="addHolding"
        @delete="deleteHolding"
      />
    </template>
  </div>
</template>
