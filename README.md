<h1> JDBC </h1>

Main goal is to demonstrate work with JDBC basic features.

<h2> Task 1. Create a utility class for working with the database. </h2>

I created a singleton class Database, which encapsulates the logic for working with the database. 
When creating an instance of this class, a connection to the DBMS should occur and a Connection 
instance should be stored. It is possible to get the Connection by calling the 
getConnection() method:

```java
Connection connection = Database.getInstance().getConnection();
```

<h2> Task 2. Create a class to initialize the database structure </h2>

I created a class called DatabaseInitService. This class has a 
public static void main(String[] args) method that reads the sql/init_db.sql file and executes 
queries from this class in the database.
To work with the database, I use the Database class I had written earlier.
The result of running this class is an initialized database with correctly created tables 
and relationships between these tables.

<h2> Task 3. Create a class to populate database tables </h2>

I created a class called DatabasePopulateService. This class has a 
public static void main(String[] args) method that reads the sql/populate_db.sql file and 
executes queries from this class in the database.
To work with the database, I used the Database class I had written earlier.
The result of running this class is populated database tables.

<h2> Task 4. Create a class to retrieve data from the database </h2>

I created a class called DatabaseQueryService. This class has methods for each file with the 
SELECT statement from the previous task. Each method:
- reads the corresponding .sql file 
- returns the desired result
To work with the database, I used the Database class I had written earlier.
The result of the task execution is methods for each SELECT query, 
which can be called, for example, as follows:

```java
List<MaxProjectCountClient> maxProjectCountClients = new DatabaseQueryService().findMaxProjectsClient();
```