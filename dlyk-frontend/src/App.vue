<script setup lang="ts">
import {useRoute} from "vue-router";
import TestPage from "@/views/TestPage.vue";

const route = useRoute();
</script>

<template>
  <div>
<!--    <router-view :key="route.fullPath"></router-view>-->
    <router-view v-slot="{ Component }">
      <transition name="fade">
        <component :is="Component" :key="route.fullPath" />
      </transition>
    </router-view>
<!--    <TestPage/>-->
  </div>
</template>

<style scoped>
</style>
