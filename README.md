START JAVA GUESSER

Set choice = -1

WHILE choice is not equal to 0

 Display:
 0) Exit
 1) Human Guesser
 2) Computer Guesser

 Display: "Please enter 0-2:"
 Read choice

 IF choice equals 1 THEN

  Display "human guesser"

  Generate a random number between 1 and 100
  Set count = 1

  REPEAT

   Display: count + ") Please enter a number:"
   Read guess

   IF guess is less than the random number
    Display "too low..."

   ELSE IF guess is greater than the random number
    Display "too high..."

   ELSE
    Display "got it!"
    Display "Very good!"
    Exit the loop

   Increase count by 1

  UNTIL guess equals the random number

 END IF

 IF choice equals 2 THEN

  Display "computer guesser"

  Set low = 1
  Set high = 100
  Set count = 1

  REPEAT

   Set guess = (low + high) / 2

   Display: count + ") I guess " + guess
   Display: "Too (H)igh, too (L)ow, or (C)orrect?"

   Read response

   IF response is H
    Set high = guess

   ELSE IF response is L
    Set low = guess

   ELSE IF response is C
    Stop guessing

   Increase count by 1

  UNTIL response equals C

 END IF

END WHILE

END PROGRAM
