<template>
  <div>
    <header class="app-shell__header">
      <NuxtLink class="brand" to="/dashboard" aria-label="FinAdvisor dashboard">
        <span class="brand__mark">FA</span>
        <span class="brand__text">FinAdvisor</span>
      </NuxtLink>

      <nav class="nav">
        <NuxtLink to="/dashboard">Dashboard</NuxtLink>
        <NuxtLink to="/clients">Clients</NuxtLink>
      </nav>
    </header>

    <main class="app-shell__main">
      <NuxtPage />
    </main>
  </div>
</template>

