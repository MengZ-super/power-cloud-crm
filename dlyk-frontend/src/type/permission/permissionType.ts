export interface Permission {
    id: number;
    name: string;
    icon: string;
    url: string;
    subPermissionList?: Permission[];
}