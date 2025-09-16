<template>
  <div id="container">
    <div class="alert alert-success" role="alert">
      <h1 id="fore">Fore 0 Fore!</h1>
      <h2>Looks like you've missed the green.</h2>
      <h3>
        This page has disappeared into the rough. Let's get you back in the
        <router-link to="/products">fairway</router-link>
      </h3>
    </div>
  </div>
</template>

<style scoped lang="scss">
#container {
  flex-grow: 1;
  padding: 5rem;
  display: flex;
  justify-content: center;
  align-items: center;
}

div {
  padding: 5rem;
  display: flex;
  flex-direction: column;
  gap: 1rem;
  align-items: center;
  justify-content: center;
}

p {
  margin: auto;
}
</style>
