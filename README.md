# CollabX
A collaborative project management system built using Java, OOP, JDBC and MySQL.

## Run

Install MySQL, create the `collabx` database and `registration` table, then update the credentials in `DBConnection.java` if needed.

Using Maven:

```powershell
mvn compile
mvn exec:java -Dexec.mainClass=Main
```

Using the included driver jar:

```powershell
javac -cp "lib\mysql-connector-j-9.4.0.jar" *.java
java -cp ".;lib\mysql-connector-j-9.4.0.jar" Main
```
