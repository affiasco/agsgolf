import { hostUrl } from './productHelpers'

export async function getReportCSV() {
  try {
    const requestUrl = `${hostUrl}/report-generator`
    const response = await fetch(requestUrl, {
      method: 'GET',
      headers: {
        'Content-Type': 'application/json',
      },
    })

    if (!response.ok) {
      throw new Error('Network response was not ok')
    }

    const blob = await response.blob()
    generateFileForDownload(blob, 'productReport.csv')
  } catch (error) {
    console.error('Error fetching csv:', error)
  }
}

function generateFileForDownload(blob: Blob | MediaSource, reportName: string) {
  const downloadUrl = URL.createObjectURL(blob)

  const link = document.createElement('a')
  link.href = downloadUrl
  link.download = reportName

  document.body.appendChild(link)
  link.click()

  document.body.removeChild(link)
  URL.revokeObjectURL(downloadUrl)
}
