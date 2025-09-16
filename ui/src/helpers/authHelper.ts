import { appUrl } from './productHelpers'
const loginUrl = `${appUrl}/login`
const logoutUrl = `${appUrl}/logout`

export async function login(username: string | null, password: string | null) {
  try {
    const loginResponse = await fetch(loginUrl, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ username, password }),
      credentials: 'include',
    })

    if (!loginResponse.ok) {
      console.error('Login failed with status', loginResponse.status)
      return loginResponse.status
    }

    return loginResponse.status
  } catch (error) {
    console.error('Error logging in:', error)
  }
}

export async function logout() {
  try {
    const logoutResponse = await fetch(logoutUrl, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      credentials: 'include',
    })

    if (!logoutResponse.ok) {
      console.error('Logout response was not ok')
    }

    return logoutResponse.status
  } catch (error) {
    console.error('Error logging out', error)
  }
}
