<template>
  <div class="login-container">
    <el-container class="login-wrapper">
      <el-aside class="login-aside">
        <div class="aside-content">
          <img src="@/assets/LoginBox.svg" alt="登录背景图" class="login-image"/>
          <div class="welcome-text">
            <h2>欢迎回来</h2>
            <p>让工作更高效，让管理更轻松</p>
          </div>
        </div>
      </el-aside>
      <el-main class="login-main">
        <div class="form-container">
          <el-form
              ref="ruleFormRef"
              :model="LoginForm"
              :rules="rules"
              label-position="top"
              class="login-form"
          >
            <div class="form-header">
              <h1 class="title">欢迎使用动力云客</h1>
              <p class="subtitle">请输入您的账号密码登录系统</p>
            </div>

            <el-form-item label="账号" prop="loginAct" class="form-item">
              <el-input
                  placeholder="请填写账号"
                  :maxLength="20"
                  v-model="LoginForm.loginAct"
                  class="custom-input"
                  prefix-icon="User"
              ></el-input>
            </el-form-item>

            <el-form-item label="密码" prop="loginPwd" class="form-item">
              <el-input
                  placeholder="请填写密码"
                  v-model="LoginForm.loginPwd"
                  show-password
                  class="custom-input"
                  prefix-icon="Lock"
              ></el-input>
            </el-form-item>

            <div class="form-footer">
              <el-checkbox v-model="LoginForm.rememberMe" class="remember-me">
                记住我
              </el-checkbox>
              <el-link type="primary" :underline="false" class="forgot-password">
                忘记密码?
              </el-link>
            </div>

            <el-button
                type="primary"
                @click="login()"
                class="login-button"
                :loading="loading"
            >
              登录
            </el-button>

            <div class="register-tip">
              还没有账号? <el-link type="primary" :underline="false">立即注册</el-link>
            </div>
          </el-form>
        </div>
      </el-main>
    </el-container>
  </div>
</template>

<script lang="ts" setup>
import type {FormInstance, FormRules} from "element-plus";
import {freeLogin, userLogin} from "@/api/user/user.ts";
import {messageTip} from "@/utils/message.ts";
import router from "@/router";
import {useTokenStore} from "@/store/userStore.ts";
import {onMounted, ref} from "vue";
import {nextTick} from "vue";

interface LoginFormData {
  loginAct: string;
  loginPwd: string;
  rememberMe: boolean;
}

const loading = ref(false);

// 免登录
onMounted(async () => {
  const token = useTokenStore().token;
  if (token) {
    const response = await freeLogin();
    if (response.code == 200) {
      await router.push('/dashboard')
    }
  }
})

const LoginForm = ref<LoginFormData>({
  loginAct: "admin",
  loginPwd: "aaa111",
  rememberMe: true,
});
const ruleFormRef = ref<FormInstance>();
const rules = ref<FormRules<LoginFormData>>({
  loginAct: [{required: true, message: "该项为必填项", trigger: "blur"}],
  loginPwd: [{required: true, message: "该项为必填项", trigger: "blur"}],
});

const login = async () => {
  if (!ruleFormRef.value) return;
  loading.value = true;
  await ruleFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        const response = await userLogin({
          loginAct: LoginForm.value.loginAct,
          loginPwd: LoginForm.value.loginPwd,
          rememberMe: LoginForm.value.rememberMe
        });

        if (response.code == 200) {
          useTokenStore().removeToken();
          if (LoginForm.value.rememberMe) {
            useTokenStore().setToken(response.data, true)
          } else {
            useTokenStore().setToken(response.data, false)
          }

          messageTip(response.msg || "登录成功", "success");
          await nextTick();
          await router.push('/dashboard')
        } else {
          messageTip(response.msg || "登录失败", "error");
        }
      } catch (err) {
        console.error('登录错误:', err);
      } finally {
        loading.value = false;
      }
    } else {
      loading.value = false;
    }
  });
};
</script>

<style scoped lang="scss">
.login-container {
  height: 100vh;
  width: 100vw;
  overflow: hidden;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
}

.login-wrapper {
  height: 100%;
  box-shadow: 0 0 30px rgba(0, 0, 0, 0.1);
  border-radius: 10px;
  overflow: hidden;
}

.login-aside {
  width: 45%;
  background: linear-gradient(to right, #4b6cb7, #182848);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  overflow: hidden;

  &::before {
    content: '';
    position: absolute;
    top: -50%;
    right: -50%;
    width: 100%;
    height: 200%;
    background: radial-gradient(circle, rgba(255,255,255,0.1) 0%, transparent 70%);
    transform: rotate(30deg);
  }
}

.aside-content {
  z-index: 1;
  text-align: center;
  padding: 2rem;
  animation: fadeIn 1s ease-in-out;
}

.login-image {
  max-width: 80%;
  height: auto;
  margin-bottom: 2rem;
  filter: drop-shadow(0 0 10px rgba(0, 0, 0, 0.2));
  transition: transform 0.3s ease;

  &:hover {
    transform: scale(1.05);
  }
}

.welcome-text {
  h2 {
    font-size: 2rem;
    margin-bottom: 0.5rem;
    font-weight: 600;
  }

  p {
    font-size: 1rem;
    opacity: 0.8;
  }
}

.login-main {
  width: 55%;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: white;
  padding: 2rem;
}

.form-container {
  width: 100%;
  max-width: 400px;
  animation: slideUp 0.8s ease;
}

.login-form {
  padding: 2rem;
  border-radius: 10px;
  background-color: white;
}

.form-header {
  text-align: center;
  margin-bottom: 2rem;

  .title {
    font-size: 1.8rem;
    color: #303133;
    margin-bottom: 0.5rem;
    font-weight: 600;
  }

  .subtitle {
    color: #909399;
    font-size: 0.9rem;
  }
}

.form-item {
  margin-bottom: 1.5rem;

  :deep(.el-form-item__label) {
    font-weight: 500;
    color: #606266;
    padding-bottom: 0.5rem;
  }
}

.custom-input {
  :deep(.el-input__inner) {
    height: 48px;
    border-radius: 8px;
    padding-left: 40px;
    transition: all 0.3s ease;

    &:focus {
      border-color: #4b6cb7;
      box-shadow: 0 0 0 2px rgba(75, 108, 183, 0.2);
    }
  }

  :deep(.el-input__prefix) {
    display: flex;
    align-items: center;
    padding-left: 10px;

    .el-icon {
      font-size: 18px;
      color: #c0c4cc;
    }
  }
}

.form-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1.5rem;
}

.remember-me {
  :deep(.el-checkbox__label) {
    color: #606266;
  }
}

.forgot-password {
  font-size: 0.9rem;
}

.login-button {
  width: 100%;
  height: 48px;
  border-radius: 8px;
  font-size: 1rem;
  font-weight: 500;
  margin-bottom: 1rem;
  background: linear-gradient(to right, #4b6cb7, #182848);
  border: none;
  transition: all 0.3s ease;

  &:hover {
    opacity: 0.9;
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(75, 108, 183, 0.3);
  }

  &:active {
    transform: translateY(0);
  }
}

.register-tip {
  text-align: center;
  font-size: 0.9rem;
  color: #909399;
  margin-top: 1rem;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(20px); }
  to { opacity: 1; transform: translateY(0); }
}

@keyframes slideUp {
  from { opacity: 0; transform: translateY(50px); }
  to { opacity: 1; transform: translateY(0); }
}

@media (max-width: 992px) {
  .login-aside {
    display: none;
  }

  .login-main {
    width: 100%;
  }
}
</style>
<!--<template>-->
<!--  <div>-->
<!--    <el-container>-->
<!--      <el-aside>-->
<!--        <img src="@/assets/LoginBox.svg" alt="登录背景图"/>-->
<!--      </el-aside>-->
<!--      <el-main>-->
<!--        &lt;!&ndash;   登录表单     &ndash;&gt;-->
<!--        <el-form-->
<!--            ref="ruleFormRef"-->
<!--            :model="LoginForm"-->
<!--            :rules="rules"-->
<!--            label-width="80px"-->
<!--        >-->
<!--          <p class="title">欢迎使用动力云客</p>-->
<!--          &lt;!&ndash; prop 可以用于表单验证&ndash;&gt;-->
<!--          <el-form-item label="账号" prop="loginAct">-->
<!--            <el-input-->
<!--                placeholder="请填写账号"-->
<!--                :maxLength="20"-->
<!--                v-model="LoginForm.loginAct"-->
<!--            ></el-input>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="密码" prop="loginPwd">-->
<!--            <el-input-->
<!--                placeholder="请填写密码"-->
<!--                v-model="LoginForm.loginPwd"-->
<!--                show-password-->
<!--            ></el-input>-->
<!--          </el-form-item>-->

<!--          <el-form-item label="" prop="">-->
<!--            <el-button type="primary" @click="login()" style="width: 100%"-->
<!--            >登录-->
<!--            </el-button-->
<!--            >-->
<!--            <el-form-item label="" prop="">-->
<!--              <el-checkbox v-model="LoginForm.rememberMe" name="记住我"-->
<!--              >记住我-->
<!--              </el-checkbox-->
<!--              >-->
<!--            </el-form-item>-->
<!--          </el-form-item>-->
<!--        </el-form>-->
<!--      </el-main>-->
<!--    </el-container>-->
<!--  </div>-->
<!--</template>-->
<!--<script lang="ts" setup>-->
<!--import type {FormInstance, FormRules} from "element-plus";-->
<!--import {freeLogin, userLogin} from "@/api/user/user.ts";-->
<!--import {messageTip} from "@/utils/message.ts";-->
<!--import router from "@/router";-->
<!--import {useTokenStore, useUserInfoStore} from "@/store/userStore.ts";-->
<!--import {onMounted} from "vue";-->

<!--interface LoginFormData {-->
<!--  loginAct: string;-->
<!--  loginPwd: string;-->
<!--  rememberMe: boolean;-->
<!--}-->

<!--// 免登录-->
<!--onMounted(async () => {-->
<!--  const token = useTokenStore().token;-->
<!--  if (token) {-->
<!--    const response = await freeLogin();-->
<!--    if (response.code == 200) {-->
<!--      await router.push('/dashboard')-->
<!--    }-->
<!--  }-->
<!--})-->

<!--const LoginForm = ref<LoginFormData>({-->
<!--  loginAct: "admin",-->
<!--  loginPwd: "aaa111",-->
<!--  rememberMe: true,-->
<!--});-->
<!--const ruleFormRef = ref<FormInstance>();-->
<!--const rules = ref<FormRules<LoginFormData>>({-->
<!--  // blur是光标离开的时候触发-->
<!--  loginAct: [{required: true, message: "该项为必填项", trigger: "blur"}],-->
<!--  loginPwd: [{required: true, message: "该项为必填项", trigger: "blur"}],-->
<!--});-->
<!--/**-->
<!-- * 登录请求-->
<!-- * @description async和await只能在异步函数中使用 而ruleFormRef.value.validate的回调函数并非声明为async-->
<!-- */-->
<!--const login = async () => {-->
<!--  // 调用表单引用ruleFormRef的验证方法( validate)-->
<!--  if (!ruleFormRef.value) return;-->
<!--  await ruleFormRef.value.validate(async (valid) => {-->
<!--    if (valid) {-->
<!--      try {-->
<!--        const response = await userLogin({-->
<!--          loginAct: LoginForm.value.loginAct, // 确保字段名与后端一致-->
<!--          loginPwd: LoginForm.value.loginPwd,-->
<!--          rememberMe: LoginForm.value.rememberMe-->
<!--        });-->
<!--        console.log('登录页面', response)-->
<!--        // 确保从正确的位置读取code 业务状态码-->
<!--        if (response.code == 200) {-->
<!--          // 移除旧的token-->
<!--          useTokenStore().removeToken();-->
<!--          // useUserInfoStore().removeUserInfo();-->
<!--          if (LoginForm.value.rememberMe) {-->
<!--            useTokenStore().setToken(response.data, true)-->
<!--          } else {-->
<!--            useTokenStore().setToken(response.data, false)-->
<!--          }-->

<!--          // 后端返回的错误信息 | 前端默认的错误信息-->
<!--          messageTip(response.msg || "登录成功", "success");-->
<!--          // nextTick 能确保Token 状态已更新，从而避免手动刷新才能跳转的问题。-->
<!--          await nextTick();-->
<!--          try {-->
<!--            await router.push('/dashboard')-->
<!--            console.log('跳转成功')-->
<!--          } catch (e) {-->
<!--            console.error('路由跳转错误:', e);-->
<!--          }-->
<!--        } else {-->
<!--          // 后端返回的错误信息 | 前端默认的错误信息-->
<!--          messageTip(response.msg || "登录失败", "error");-->
<!--        }-->
<!--      } catch (err) {-->
<!--        console.log('err', err)-->
<!--      }-->
<!--    }-->
<!--  });-->
<!--};-->


<!--</script>-->
<!--<style scoped>-->
<!--.el-aside {-->
<!--  width: 40%;-->
<!--  background-color: black;-->
<!--  text-align: center;-->
<!--}-->

<!--.el-main {-->
<!--  height: calc(100vh);-->
<!--  background-color: aliceblue;-->
<!--}-->

<!--.img {-->
<!--  width: 80%;-->
<!--  height: calc(100vh);-->
<!--  background-image: url("@/assets/LoginBox.svg");-->
<!--}-->

<!--.el-form {-->
<!--  width: 60%;-->
<!--  margin: auto;-->
<!--}-->

<!--.title {-->
<!--  text-align: center;-->
<!--  margin-bottom: 25px;-->
<!--}-->
<!--</style>-->
