# start-dev.ps1 - Start backend and frontend in separate PowerShell windows
param(
  [string]$BackendProfile = 'h2'
)

$repo = Split-Path -Parent $MyInvocation.MyCommand.Path

# Start backend
Start-Process -NoNewWindow -FilePath pwsh -ArgumentList "-NoExit","-Command","cd '$repo/server'; mvn -Dspring-boot.run.profiles=$BackendProfile spring-boot:run"

# Start frontend
Start-Process -NoNewWindow -FilePath pwsh -ArgumentList "-NoExit","-Command","cd '$repo/client'; npm install; npm run start:client"
