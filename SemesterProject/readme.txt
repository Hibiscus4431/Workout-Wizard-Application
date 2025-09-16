======================================
--------------------------------------
--- Instructions for Program Usage ---
--------------------------------------
======================================

By this point, this you should haved opened/unzipped (and be currently in) a folder
called SemesterProject. To continue further, view the instructions below. PROJECT
SET UP contains information for viewing the project report, setting up the program in
various ways, and generating JavaDocs.

++++++++++++++
--------------
PROJECT SET UP
--------------
++++++++++++++

==========================
To view the project report
==========================

The project is included in this folder (SemesterProject) in a pdf named Project Report.

================================================
Viewing a zipped, unbuilt version of the project
================================================
A zipped version of our project that has been exported via NetBeans is available
in a folder called Zipped Code, if needed.

========================================
Opening the build version of the project
========================================
1. Navigate to the WorkoutWizard folder in the SemesterProject folder.
2. You now have two options: running a double click with external libraries or a
   double click as a single item.
	---
	Running Single Double-Click
	---
		a. Navigate to the store folder
		b. Double click the WorkoutWizard jar file
	---
	Running Double-Click with Outside Lib Folder
	---
		a. Nagivate instead to the dist folder
		b. Double click the WorkoutWizard jar file
3. NOTE: A txt file will be created directly next to the used jar file (if one doesn't
   already exist) called workouts.txt. Please make sure to have the folders and any
   needed items to run (such as lib for the outside lib folder optopn) in a location where
   this file creation is allowed. The file is created relative to the working directory.
4. NOTE: The version you use is IMPORTANT! Each build version will have a separate
   workouts.txt file, and therefor different persistances.

==============================
Opening in NetBeans & Building
==============================
The program can also be opened in NetBeans if the unbuilt, zipped code version
is unzipped and the project within is open and run in NetBeans. If the program needs
to be built from this point, you can right click on WorkoutWizard in the Projects area
and click Build to get a jar version that needs the lib folder near it. If you would like
to build a version with only a single jar file needed, follow these instructions:
1. Navigate to the Files section in NetBeans
2. Right click on the build.xml file
3. Click to Run Target > Other Targets > package-for-store
The build with the lib needed will be in the dist folder, the single file version would
be in the store folder associated with THIS version of the project. These can then be
run as mentioned above, but with the dist and store folders attached to the newly unzipped
version of the program.

========
JavaDocs
========
JavaDocs for this program can be obtained by opening the program in NetBeans then clicking
Run > Generate JavaDoc (WorkoutWizard) from the toolbar.

+++++++++++++
-------------
PROJECT USAGE
-------------
+++++++++++++

Once opened, the project can be used as seen fit. However, a direct exemplary use case
has been provided below.

==================
Exemplary Use Case
==================
1. Open the program by your preferred method
	- You should now see a home screen with various button choices
	  and a body diagram.
2. View the muscle information:
	- Hover over any of the buttons to the middle/right (Show all or muscle names)
		+ You should now see the body image change to see the related muscle(s)
	- Click on any of these buttons to view information about the muscle(s)
		+ This should open a small popup window; multiple of these can be opened
		  at once so that you can compare muscle groups.
	- Close these windows once you are done reading
3. NOTE: If at any time you wish to return to the main screen after switching to another
   in the following steps, there is a "Back" button provided on every page for you
   convenience.
4. Take the survey:
	- Click the "Survey (make a workout)" button
		+ This should change the screen to a different display with a form
	- Fill out the form
		+ Note: As directed at the top of the screen, you must select an option
		  for all the questions containing circular (radio) buttons. If this is
		  not done, a message at the bottom of the screen will ask you to finish
		  filling out the form (the workout will not be created) when you attempt
		  to submit the form.
	- Click "Submit"
		+ If the submission is successful, a confirmation message will display at
		  the bottom of the screen
		+ NOTE: This workout is NOT saved yet, but it is viewable as your latest
		  workout, where you can save it for later use.
	- Click "Back" to return to the main menu screen
5. View your latest workout (most recently created survey results for this use
   of the program):
	- Click the "Latest workout" button
		+ This should change the screen to a different display with your workout
		  created from the last use of the survey.
	- Read over your workout
	- If you are satisfied with your workout, save it by clicking the "Save to File"
	  button at the top of the screen.
		+ If you are not satisfied with it, you may return to the survey and
		  change your survey answers, hitting submit to create a new workout.
		+ NOTE: You only need to click this button ONCE. If you would like to save
		  this workout more than once in a row to your saved workouts, you can click
		  the "Save to File" button again and it will do so.
	- Click "Back" to return to the main menu screen
6. View your saved workouts:
	- Click the "Saved workouts" button
		+ This should change the screen to a different display with all your saved
		  workouts displayed
	- Read over your saved workouts
	- Click the "Back" button
		+ NOTE: There is another button on this screen - we will return to
		  this later.
7. Close and Reopen the program
	- This is to show the persistance element
8. Reopen the SAME version of the program as you were just using
	- This is necessary to have the same workouts.txt file for persistance
9. Repeat step 6, exluding the last step (clicking back) to return to the saved workouts
	- You should see that your workouts have been saved and are still visable
10. Clearing your saved workouts:
	- Click "Clear Workouts"
		+ You will see the text change to say you have no workouts. Your
		  workouts file has been cleared.
	- Click the "Back" button to return to the main menu
11. View the credits
	- Click the "Credits (sources" button
		+ This should change the screen to display all our credits information
	- The text panel on this screen can be scrolled to view all the information
		+ You cannot edit this field, but you can select text from here to copy
		  links for outside use/review.
	- Click the "Back" button to return to the main menu screen
		+ Note: it is located at the bottom of the screen
12. Exit the program