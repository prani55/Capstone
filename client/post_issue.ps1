$body = @{ title='Smoke Test Issue'; description='Created by smoke test'; status='OPEN'; priority='LOW' } | ConvertTo-Json
$r = Invoke-RestMethod -Uri 'http://localhost:8080/api/issues' -Method Post -Body $body -ContentType 'application/json'
$r | ConvertTo-Json | Out-File 'client\\smoke_create_response.json' -Encoding utf8
Write-Output "CREATED_ID:$($r.id)"
