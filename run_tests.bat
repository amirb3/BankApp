@echo off
echo Compiling AccountManager and Account classes...
javac -d . src\main\java\ab\*.java

echo.
echo Compiling AccountManagerTest class...
javac -cp . -d . src\test\java\ab\AccountManagerTest.java

echo.
echo Running AccountManager tests...
echo ===============================
java ab.AccountManagerTest

echo.
echo Test execution complete!
pause
