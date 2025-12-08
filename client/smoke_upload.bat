@echo off
REM Usage: smoke_upload.bat <issueId>
cd /d %~dp0
curl -v -F "files=@%~dp0smoke-test-file.txt" "http://localhost:8080/api/issues/%1/attachments"
