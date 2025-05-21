<template>
  <div>
    <el-container>
      <el-aside>
        <img src="@/assets/LoginBox.svg" alt="登录背景图"/>
      </el-aside>
      <el-main>
        <!--   登录表单     -->
        <el-form
            ref="ruleFormRef"
            :model="LoginForm"
            :rules="rules"
            label-width="80px"
        >
          <p class="title">欢迎使用动力云客</p>
          <!-- prop 可以用于表单验证-->
          <el-form-item label="账号" prop="loginAct">
            <el-input
                placeholder="请填写账号"
                :maxLength="20"
                v-model="LoginForm.loginAct"
            ></el-input>
          </el-form-item>
          <el-form-item label="密码" prop="loginPwd">
            <el-input
                placeholder="请填写密码"
                v-model="LoginForm.loginPwd"
                show-password
            ></el-input>
          </el-form-item>

          <el-form-item label="" prop="">
            <el-button type="primary" @click="login()" style="width: 100%"
            >登录
            </el-button
            >
            <el-form-item label="" prop="">
              <el-checkbox v-model="LoginForm.rememberMe" name="记住我"
              >记住我
              </el-checkbox
              >
            </el-form-item>
          </el-form-item>
        </el-form>
      </el-main>
    </el-container>
  </div>
</template>
<script lang="ts" setup>
import type {FormInstance, FormRules} from "element-plus";
import {freeLogin, userLogin} from "@/api/user/user.ts";
import {messageTip} from "@/utils/message.ts";
import router from "@/router";
import {useTokenStore, useUserInfoStore} from "@/store/userStore.ts";
import {onMounted} from "vue";

interface LoginFormData {
  loginAct: string;
  loginPwd: string;
  rememberMe: boolean;
}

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
  // blur是光标离开的时候触发
  loginAct: [{required: true, message: "该项为必填项", trigger: "blur"}],
  loginPwd: [{required: true, message: "该项为必填项", trigger: "blur"}],
});
/**
 * 登录请求
 * @description async和await只能在异步函数中使用 而ruleFormRef.value.validate的回调函数并非声明为async
 */
const login = async () => {
  // 调用表单引用ruleFormRef的验证方法( validate)
  if (!ruleFormRef.value) return;
  await ruleFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        const response = await userLogin({
          loginAct: LoginForm.value.loginAct, // 确保字段名与后端一致
          loginPwd: LoginForm.value.loginPwd,
          rememberMe: LoginForm.value.rememberMe
        });
        console.log('登录页面', response)
        // 确保从正确的位置读取code 业务状态码
        if (response.code == 200) {
          // 移除旧的token
          useTokenStore().removeToken();
          // useUserInfoStore().removeUserInfo();
          if (LoginForm.value.rememberMe) {
            useTokenStore().setToken(response.data, true)
          } else {
            useTokenStore().setToken(response.data, false)
          }

          // 后端返回的错误信息 | 前端默认的错误信息
          messageTip(response.msg || "登录成功", "success");
          // nextTick 能确保Token 状态已更新，从而避免手动刷新才能跳转的问题。
          await nextTick();
          try {
            await router.push('/dashboard')
            console.log('跳转成功')
          } catch (e) {
            console.error('路由跳转错误:', e);
          }
        } else {
          // 后端返回的错误信息 | 前端默认的错误信息
          messageTip(response.msg || "登录失败", "error");
        }
      } catch (err) {
        console.log('err', err)
      }
    }
  });
};


</script>
<style scoped>
.el-aside {
  width: 40%;
  background-color: black;
  text-align: center;
}

.el-main {
  height: calc(100vh);
  background-color: aliceblue;
}

.img {
  width: 80%;
  height: calc(100vh);
  background-image: url("@/assets/LoginBox.svg");
}

.el-form {
  width: 60%;
  margin: auto;
}

.title {
  text-align: center;
  margin-bottom: 25px;
}
</style>
