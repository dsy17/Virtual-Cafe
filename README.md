# Virtual-Cafe
A virtual cafe system built with Java using a client-server architecture.

## Requirements
- Java 17 or later

Maven does not need to be installed: the project includes the Maven Wrapper (`mvnw`), which downloads the right version on first use.

## Build
```sh
./mvnw clean package
```
On Windows, use `mvnw.cmd` instead of `./mvnw`.

## Run
Start the server (barista) in one terminal:
```sh
java -cp target/classes Barista
```

Then start one or more clients (customers) in other terminals:
```sh
java -cp target/classes Customer
```

## Commands
| Command | Description |
|---|---|
| `menu` | Show the menu |
| `order 2 coffee and 1 tea` | Place an order |
| `order status` | Check the status of your order |
| `exit` | Leave the cafe |
