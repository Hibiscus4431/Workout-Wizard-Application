// Packaging
package gui_and_survey;

// Imports
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.Hashtable;
import static gui_and_survey.GuiFrame.latestWorkout;
import javax.swing.JPanel;
import model.WorkoutBuilder;

/**
* Displays and handles survey form
* @author Emily Moody (original version), Rebecca DeCaro (edits)
*/
public class WorkoutForm extends JPanel {

    private int[] results = new int[11]; // Array to store results
    private WorkoutBuilder tempWorkout;  // Temporary WorkoutBuilder holder variable

    /**
     * Constructs WorkoutForm object; Sets survey items to needed values/appearances
     * @param tabPane 
     */
    public WorkoutForm(JTabbedPane tabPane) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); // Vertical BoxLayout to stack components

        // Label to display notice issues with entered values
        JLabel submitNote = new JLabel(" ");
        
        // Back button
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Back tab
                tabPane.setSelectedIndex(0);
                submitNote.setText(" ");
            }
        });
        add(backButton);
        
        // Instructions
        JLabel instructions = new JLabel("NOTE: Please make sure to select an option for every question with circular buttons.");
        add(instructions);
        
        // Create a panel to hold all the questions
        JPanel questionsPanel = new JPanel();
        questionsPanel.setLayout(new BoxLayout(questionsPanel, BoxLayout.Y_AXIS)); // Vertical BoxLayout for questions

        // Question 1
        questionsPanel.add(createQuestionPanel("1. What style of workout do you want?",
                createRadioButtons("Bodybuilding", "Calisthenics", "Crossfit"), 0));

        // Question 2
        questionsPanel.add(createQuestionPanel("2. What goals do you wish to achieve? - Select 0-4 options below.",
                createCheckboxes("Building muscle", "Gaining skills", "Increasing athleticism", "Shedding fat"), 1));

        // Question 3
        questionsPanel.add(createQuestionPanel("3. Do you have access to a gym?",
                createRadioButtons("Yes", "No"), 2));

        // Question 4
        questionsPanel.add(createQuestionPanel("4. Which muscle groups do you intend on working out? - Select 0-2 options below.",
                createCheckboxes("Upper body", "Lower body"), 3));

        // Question 5
        questionsPanel.add(createQuestionPanel("5. How many days per week can you realistically commit to exercise?",
                createTimeSlider(1, 7), 4));

        // Question 6
        questionsPanel.add(createQuestionPanel("6. How much time do you have available to work out per day?",
                createRadioButtons("15 minutes", "30 minutes", "45 minutes", "1 hour", "1.5 hours"), 5));

        // Question 7
        questionsPanel.add(createQuestionPanel("7. How often do you need a break between exercises?",
                createRadioButtons("After every exercise", "After every other exercises", "After a few exercises", "No breaks needed"), 6));

        // Question 8
        questionsPanel.add(createQuestionPanel("8. How long of a break do you need between exercises?",
                createSliderWithLabels(30, 240, 30, 30, "30s", "4 min"), 7));

        // Question 9
        questionsPanel.add(createQuestionPanel("9. On a scale of 1-5, how comfortable are you in advanced workouts?",
                createSliderWithLabels(1, 5, 1, 1, "Not comfortable", "Comfortable"), 8));

        // Question 10
        questionsPanel.add(createQuestionPanel("10. On a scale of 1-5, do you want your workout to focus on gaining muscle or losing weight?",
                createSliderWithLabels(1, 5, 1, 1, "Gaining muscle", "Losing weight"), 9));

        // Question 11
        questionsPanel.add(createQuestionPanel("11. On a scale of 1-5, how intense of a workout do you prefer?",
                createSliderWithLabels(1, 5, 1, 1, "Not very intense", "Intense"), 10));

        // Add space between questions
        for (Component comp : questionsPanel.getComponents()) {
            if (comp instanceof JPanel) {
                ((JPanel) comp).add(Box.createVerticalStrut(10)); // Add vertical space between questions
            }
        }

        // Restrict slider's space to about half of the screen
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int sliderWidth = screenSize.width / 2;
        Component[] sliderComponents = ((JPanel) questionsPanel.getComponent(7)).getComponents(); // Retrieve the JPanel containing the slider
        if (sliderComponents.length > 0 && sliderComponents[0] instanceof JSlider) {
            ((JSlider) sliderComponents[0]).setPreferredSize(new Dimension(sliderWidth, ((JSlider) sliderComponents[0]).getPreferredSize().height));
        }

        // Add the questions panel to a scroll pane with vertical scrollbar
        JScrollPane scrollPane = new JScrollPane(questionsPanel);
        scrollPane.setPreferredSize(new Dimension(1000, 750));
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        // Wrap the scroll pane with another panel to add a border
        JPanel borderedPanel = new JPanel(new BorderLayout());
        borderedPanel.setBorder(new EmptyBorder(0, 10, 0, 10)); // 10-pixel border on the left and right sides
        borderedPanel.add(scrollPane);

        add(borderedPanel);

        // Submit Button
        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Verification of valid input
                if (results[0] == 0 || results[2] == 0 || results[5] == 0 || results[6] == 0 ) {   // Invalid input
                        submitNote.setText("Your workout has not been saved. Please make sure select an option for every question with circular buttons.");
                } else {    // Valid input - builds a new workout and puts in in Latest Workout
                        if (results[4] == 0) { results[4] = 1; }    // Correcting for slider default
                        if (results[7] == 0) { results[7] = 30; }    // Correcting for slider default
                        if (results[8] == 0) { results[8] = 1; }    // Correcting for slider default
                        if (results[9] == 0) { results[9] = 1; }    // Correcting for slider default
                        if (results[10] == 0) { results[10] = 1; }  // Correcting for slider default
                        tempWorkout = new WorkoutBuilder("", results);
                        latestWorkout.clearWorkouts();
                        latestWorkout.addWorkout(tempWorkout);
                        submitNote.setText("Your workout has been built. Please see \"Latest Workout\" to view and save your workout.");
                }
                printResults();
            }
        });
        add(submitButton);
        
        add(submitNote);
        
    }

    /**
     * Helper method to create a panel with a question label and components
     * @param question
     * @param component
     * @param index
     * @return JPanel
     */
    private JPanel createQuestionPanel(String question, JComponent component, int index) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // Vertical BoxLayout for question and components
        JLabel questionLabel = new JLabel(question);
        questionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(questionLabel);
        component.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(component);

        // Store result in the array based on the question type
        if (component instanceof JRadioButton) {
            JRadioButton radioButton = (JRadioButton) component;
            radioButton.addActionListener(e -> {
                if (radioButton.isSelected()) {
                    results[index] = panel.getComponentZOrder(radioButton) + 1;
                }
            });
        } else if (component instanceof JSlider) {
            JSlider slider = (JSlider) component;
            slider.addChangeListener(e -> results[index] = slider.getValue());
        } else if (component instanceof JPanel) {
            JPanel innerPanel = (JPanel) component;
            if (innerPanel.getComponent(0) instanceof JRadioButton) { // Check if it's a radio button panel
                ButtonGroup group = new ButtonGroup();
                for (Component comp : innerPanel.getComponents()) {
                    if (comp instanceof JRadioButton) {
                        JRadioButton radioButton = (JRadioButton) comp;
                        group.add(radioButton);
                        int radioButtonIndex = innerPanel.getComponentZOrder(radioButton);
                        radioButton.addActionListener(e -> {
                            if (radioButton.isSelected()) {
                                results[index] = radioButtonIndex + 1;
                            }
                        });
                    }
                }
            } else { // It must be a checkbox panel
                for (Component comp : innerPanel.getComponents()) {
                    if (comp instanceof JCheckBox) {
                        JCheckBox checkBox = (JCheckBox) comp;
                        int checkBoxIndex = innerPanel.getComponentZOrder(checkBox);
                        checkBox.addActionListener(e -> {
                            int weight = 1 << checkBoxIndex;
                            if (checkBox.isSelected()) {
                                results[index] |= weight; // Set the corresponding bit to 1
                            } else {
                                results[index] &= ~weight; // Set the corresponding bit to 0
                            }
                        });
                    }
                }
            }
        }
        return panel;
    }



    /**
     * Helper method to create radio buttons with the same button group
     * @param options
     * @return JPanel
     */
    private JPanel createRadioButtons(String... options) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // Vertical BoxLayout for radio buttons
        ButtonGroup group = new ButtonGroup();
        for (String option : options) {
            JRadioButton radioButton = new JRadioButton(option);
            group.add(radioButton);
            panel.add(radioButton);
        }
        return panel;
    }

    /**
     * Helper method to create checkboxes
     * @param options
     * @return JPanel
     */
    private JPanel createCheckboxes(String... options) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // Vertical BoxLayout for checkboxes
        for (String option : options) {
            JCheckBox checkBox = new JCheckBox(option);
            panel.add(checkBox);
        }
        return panel;
    }

    /**
     * Helper method to create a slider with labels
     * @param min
     * @param max
     * @param initial
     * @param spacing
     * @param minLabel
     * @param maxLabel
     * @return JSlider
     */
    private JSlider createSliderWithLabels(int min, int max, int initial, int spacing, String minLabel, String maxLabel) {
        JSlider slider = new JSlider(min, max, initial);
        slider.setMajorTickSpacing(spacing);
        slider.setPaintTicks(true);
        Hashtable<Integer, JLabel> labels = new Hashtable<>();
        labels.put(min, new JLabel(minLabel));
        labels.put(max, new JLabel(maxLabel));
        slider.setLabelTable(labels);
        slider.setPaintLabels(true);
        slider.setSnapToTicks(true); // Set snap-to-ticks property to true
        return slider;
    }

    /**
     * Helper method to create the time per week slider
     * @param min
     * @param max
     * @return JSlider
     */
    private JSlider createTimeSlider(int min, int max) {
        JSlider slider = new JSlider(JSlider.HORIZONTAL, min, max, min);
        slider.setMajorTickSpacing(1);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        return slider;
    }

    /**
     * Method to print results to terminal/output
     * Left over blank method for debugging purposes:
     *  - Uncomment the lines inside the method to restore usage
     */
    private void printResults() {
        // System.out.println("Results:");
        // System.out.println(Arrays.toString(results));
    }

}
