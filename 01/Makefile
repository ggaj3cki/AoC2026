.PHONY: run sample generate_test

run: Main.java data/input.txt
	java Main.java data/input.txt

sample: Main.java data/sample.txt
	java Main.java data/sample.txt

generate_test: TestDataGenerator.java Main.java 
	java TestDataGenerator.java
	java Main.java data/test_input.txt