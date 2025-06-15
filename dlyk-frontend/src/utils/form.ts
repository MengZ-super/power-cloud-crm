// utils/form.ts
export function usePartialForm<T extends object>(initial: Partial<T> = {}) {
    const form = ref<Partial<T>>(initial);

    const field = <K extends keyof T>(key: K, defaultValue: T[K] | '' = '') =>
        computed({
            get: () => form.value?.[key] ?? defaultValue,
            set: (val) => form.value = { ...form.value, [key]: val }
        });

    return { form, field };
}

//组件中使用示例
// const { form: myInfoForm, field } = usePartialForm<User>();
//
// const fields = {
//     loginAct: field('loginAct'),
//     name: field('name'),
//     phone: field('phone'),
//     email: field('email')
// };