<template>
  <div id="footer-container">
    <div>
      <div id="ags-info">
        <div>
          <p>Annapolis Golf Supply</p>
          <base-button class="btn-link" @click.prevent="$emit('open-login')" v-if="!loggedIn"
            >Admin Login</base-button
          >
          <base-button class="btn-link" @click.prevent="$emit('logout')" v-else
            >Admin Logout</base-button
          >
        </div>
        <div id="ffim">
          <p>Software provided by Fiasco FOREcast Inventory Management, 2025</p>
        </div>
        <div id="contact-info">
          <p>Contact us: 1-800-AGS-GOLF</p>
          <p>Email: buynow@agsgolf.com</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { defineProps } from 'vue'

defineProps({
  loggedIn: {
    type: Boolean,
    required: true,
    validator: (value: boolean) => {
      return typeof value === 'boolean'
    },
  },
})
</script>

<style scoped lang="scss">
#footer-container {
  width: 100%;
  border-top: 1px solid black;

  display: flex;
  justify-content: center;
  align-items: center;
  padding: 0;
  box-sizing: border-box;

  div {
    width: 100%;
  }
}

#ags-info {
  width: 80%;
  display: flex;
  justify-content: space-between;
  margin: 1rem 0;
  font-size: 1.1rem;

  p {
    margin: 0;
  }

  div {
    margin: 0 3rem;
  }

  #contact-info {
    display: flex;
    flex-direction: column;
    align-items: flex-end;
  }
}

#ffim {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  font-size: 0.75rem;
  padding: 0;
}
</style>
