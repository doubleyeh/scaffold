import md5 from 'crypto-js/md5'

// MD5加密，不可逆
export function encryptByMd5(password) {
  return md5(password).toString()
}
