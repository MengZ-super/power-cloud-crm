<script setup lang="ts">
// do not use same name with ref
interface LoginForm {
  username: string;
  password: string;
}
const LoginForm = ref<LoginForm>({
  username: "",
  password: "",
  rememberMe: true,
});
</script>

<template>
  <div>
    <el-container>
      <!-- 左边 -->
      <el-aside>
        <img
          style="width: 80%; height: calc(100vh)"
          src="@/assets/loginBox.svg"
          alt=""
        />
      </el-aside>
      <!-- 右边 -->
      <el-main>
        <p class="title">欢迎使用动力云客</p>

        <el-form :model="LoginForm" label-width="auto" style="max-width: 600px">
          <el-form-item label="账号">
            <el-input v-model="LoginForm.username" />
          </el-form-item>
          <el-form-item label="密码">
            <el-input v-model="LoginForm.password" />
          </el-form-item>
          <el-form-item label="记住我">
            <el-checkbox v-model="rememberMe" name="记住我"></el-checkbox>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="onSubmit">登录</el-button>
          </el-form-item>
        </el-form>
      </el-main>
    </el-container>
  </div>
</template>

<style scoped>
.el-aside {
  background-color: black;
  color: #333;
  width: 40%;
  text-align: center;
}
.el-main {
  background-color: #e9eef3;
  /* 高度为屏幕高度的100% */
  height: calc(100vh);
}
title {
  font-size: 40px;
}
.el-form {
  width: 60%;
}
</style>
