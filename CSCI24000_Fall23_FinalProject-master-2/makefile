all: 
	javac *.java

run: all
	java Main.java

clean: 
	rm *.class

backup: #Good for saving the entire project
		git add .
		git commit -a -m "Saved minor progress"
		git push 

jar: all
	jar cfm theater.jar manifest.txt *.class 
	java -jar theater.jar

