<script setup lang="ts">
import {onMounted} from "vue";
import {getUserById} from "@/api/user.ts";

const userDetail = ref({})

const route = useRoute();

onMounted(async () => {
  // 从路由参数中获取id 默认string 类型
  const id = Number(route.params.id);
  const response = await getUserById(id);
  userDetail.value = response.data
})
</script>

<template>
  <div>
    {{ userDetail }}
  </div>
</template>

<style scoped>

</style>