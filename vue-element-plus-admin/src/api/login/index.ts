import { useAxios } from '@/hooks/web/useAxios'
import type { UserInfo, UserLoginType, UserType } from './types'

const request = useAxios()

export const loginApi = (data: UserLoginType) => {
  return request.post({
    url: '/api/login',
    data
  })
}

export const loginOutApi = () => {
  return request.get({ url: '/api/logout' })
}

export const getUserInfo = () => {
  return request.get<{
    data: UserInfo
  }>({ url: '/api/userinfo' })
}

export const getUserListApi = ({ params }: AxiosConfig) => {
  return request.get<{
    total: number
    list: UserType[]
  }>({ url: '/user/list', params })
}

export const getAdminRoleApi = ({ params }) => {
  return request.get<{
    list: AppCustomRouteRecordRaw[]
  }>({ url: '/role/list', params })
}

export const getTestRoleApi = ({ params }) => {
  return request.get<{
    list: string[]
  }>({ url: '/role/list', params })
}
