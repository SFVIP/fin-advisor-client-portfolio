<script setup lang="ts">
import type { AdvisorNote } from '~/types/api'

withDefaults(defineProps<{
  notes: AdvisorNote[]
  busy?: boolean
}>(), {
  busy: false
})

const emit = defineEmits<{
  add: [content: string]
  delete: [noteId: number]
}>()

const content = ref('')

const submit = () => {
  const value = content.value.trim()
  if (!value) {
    return
  }
  emit('add', value)
  content.value = ''
}

const deleteNote = (noteId: number) => emit('delete', noteId)

const formatDate = (value: string) =>
  new Intl.DateTimeFormat('en-MY', {
    dateStyle: 'medium',
    timeStyle: 'short'
  }).format(new Date(value))
</script>

<template>
  <section class="section-block">
    <div class="section-heading">
      <h2>Advisor Notes</h2>
    </div>

    <form class="note-form" @submit.prevent="submit">
      <textarea v-model="content" maxlength="1000" required rows="4" placeholder="Add advisor note" />
      <button class="button button--secondary" type="submit" :disabled="busy">
        Add Note
      </button>
    </form>

    <div class="notes-list">
      <article v-for="note in notes" :key="note.id" class="note-item">
        <p>{{ note.content }}</p>
        <div class="note-date-button">
          <time :datetime="note.createdAt">{{ formatDate(note.createdAt) }}</time>
          <button type="button" :disabled="busy" @click="deleteNote(note.id)">
            Delete
          </button>
        </div>
      </article>

      <p v-if="notes.length === 0" class="empty-text">No notes yet</p>
    </div>
  </section>
</template>

