export type UserLoginType = {
  username: string
  password: string
}

export type UserType = {
  username: string
  password: string
  role: string
  roleId: string
}

export type UserInfo = {
  id: number
  userName: string
  password: string
  nickName: string
  phone: string
  gender: number
  state: number
  roles: object[]
}
