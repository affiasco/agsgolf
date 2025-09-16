import { type User } from '@/types/user.type'
import { appUrl } from './productHelpers'
const adminUrl = `${appUrl}/api/admin`

export async function getAdminData() {
  try {
    const response = await fetch(adminUrl, {
      method: 'GET',
      headers: { 'Content-Type': 'application/json' },
      credentials: 'include',
    })

    const data = await response.json()
    return data
  } catch (error) {
    throw new Error(`Error fetching admins: ${error}`)
  }
}

export async function addNewAdmin(user: User) {
  const { username, password } = user

  try {
    const response = await fetch(adminUrl, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        username,
        password,
      }),
      credentials: 'include',
    })

    if (!response.ok) {
      throw new Error('Response to create new admin was not ok')
    }

    return response.status
  } catch (error) {
    console.error('Error creating new admin: ', error)
  }
}

export async function removeAdmin(user: User) {
  const userId = await getUserId(user)

  const response = await fetch(`${adminUrl}/${userId}`, {
    method: 'DELETE',
    headers: { 'Content-Type': 'application/json' },
    credentials: 'include',
  })

  return response.status
}

async function getUserId(user: User) {
  const username = user.username
  let userId = null

  const response = await fetch(adminUrl, {
    method: 'GET',
    headers: { 'Content-Type': 'application/json' },
    credentials: 'include',
  })

  const allUsers = await response.json()
  if (allUsers.length > 1) {
    allUsers.forEach((user: any) => {
      if (user.username.trim().toLowerCase() === username?.trim().toLowerCase()) {
        userId = user.id
      }
    })

    return userId
  }
}
