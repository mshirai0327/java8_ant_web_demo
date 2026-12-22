@echo off
rem Export the list of employees who have not taken the health checkup.
rem Usage: not_examined.bat [fiscal year]
setlocal
cd /d "%~dp0"
java -cp "lib\*" jp.example.kenko.batch.NotExaminedListBatch batch.properties %1
set RC=%ERRORLEVEL%
echo exit code: %RC%
exit /b %RC%
