import type {
  AdvisorNote,
  ClientDetail,
  ClientRequest,
  ClientSummary,
  Dashboard,
  Holding,
  HoldingRequest
} from '~/types/api'

export const useApi = () => {
  const config = useRuntimeConfig()
  const apiBase = config.public.apiBase

  const request = <T>(path: string, options?: Parameters<typeof $fetch<T>>[1]) =>
    $fetch<T>(`${apiBase}${path}`, options)

  return {
    getDashboard: () => request<Dashboard>('/dashboard'),
    listClients: () => request<ClientSummary[]>('/clients'),
    getClient: (id: number) => request<ClientDetail>(`/clients/${id}`),
    createClient: (payload: ClientRequest) =>
      request<ClientDetail>('/clients', {
        method: 'POST',
        body: payload
      }),
    updateClient: (id: number, payload: ClientRequest) =>
      request<ClientDetail>(`/clients/${id}`, {
        method: 'PUT',
        body: payload
      }),
    addHolding: (clientId: number, payload: HoldingRequest) =>
      request<Holding>(`/clients/${clientId}/holdings`, {
        method: 'POST',
        body: payload
      }),
    deleteHolding: (clientId: number, holdingId: number) => 
      request<void>(`/clients/${clientId}/holdings/${holdingId}`, {
        method: 'DELETE',
      }),
    addNote: (clientId: number, content: string) =>
      request<AdvisorNote>(`/clients/${clientId}/notes`, {
        method: 'POST',
        body: { content }
      }),
    deleteNote: (clientId: number, noteId: number) => 
      request<void>(`/clients/${clientId}/node/${noteId}`, {
        method: 'DELETE',
      })
  }
}

