/*The explore roles page is dedicated to allow the user to enter their role and figure out what their purpose within the organisation is*/

package com.mycompany.zerohungerapp;

//Imported utilities

import javax.swing.*;
import java.awt.*;

//JFrame GUI window

public class ExploreRolesPage extends JFrame {
    
    //goBackToHome function declared for later
    
    private void goBackToHome() {
            new BecomeMemberSection().setVisible(true);
            dispose();
        }

    
    //Declaring input field for user and display area for outcome
    
    private JTextField roleInputField;
    private JTextArea roleDisplayArea;

    //Array list for the different roles that a member can have and what each role does and how it is displayed for the user in the display area
    
    private Role[] roles = {
            new Role("Manager", "Description for Manager goes here."),
            new Role("Admin", "Description for Admin goes here."),
            new Role("Collector", "Description for Collector goes here."),
            new Role("Distributor", "Description for Distributor goes here."),
            new Role("Driver", "Description for Driver goes here."),
            new Role("Packer", "Description for Packer goes here."),
            new Role("Organiser", "Description for Organiser goes here.")
    };

    //Adjusting GUI window preferences
    
    public ExploreRolesPage() {
        setTitle("Explore Roles");
        setSize(500, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        //Declaring a label for the title that is centered and with a font size of 20

        JLabel title = new JLabel("Explore Volunteer Roles", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(20f));
        add(title, BorderLayout.NORTH);

        //The input field has a limit of 15 characters and buttons to compliment the required functions of this page
        
        roleInputField = new JTextField(15);
        JButton exploreBtn = new JButton("Explore");
        JButton backBtn = new JButton("Go Back");

        //The panels that have the text, input field, and buttons within the window are added here
        
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Enter role:"));
        inputPanel.add(roleInputField);
        inputPanel.add(exploreBtn);

        //The input panel is all at the top of the screen
        
        add(inputPanel, BorderLayout.NORTH);

        //Here the display area is declared and adjusted (font size)
        
        roleDisplayArea = new JTextArea();
        roleDisplayArea.setEditable(false);
        roleDisplayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        //Declaring and adding a scroll panel for reading text that is too long
        
        JScrollPane scrollPane = new JScrollPane(roleDisplayArea);
        add(scrollPane, BorderLayout.CENTER);

        //Placing the back button at the bottom of the window
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);
        
        //Code from earlier to close current window using x rather than the whole app - Nerijus Kmitas
        
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void
                    windowClosing(java.awt.event.WindowEvent e) {
                        goBackToHome();
                    }
        });

        //When the explore button is pressed the searchRole() function is called
        
        exploreBtn.addActionListener(e -> searchRole());
        
        //When the back button is pressed, the window goes back to BecomeMemberSection and disposes of the ExploreRolesPage
        
        backBtn.addActionListener(e -> {
            dispose();
            new BecomeMemberSection().setVisible(true);
        });
    }
    
    //Here is the code for the searchRole() function that will be called when the explore role button is pressed

    private void searchRole() {
        String input = roleInputField.getText().trim().toLowerCase();

        //If statement saying if the input field is empty but the explore button is clicked to display the following message:
        
        if (input.isEmpty()) {
            roleDisplayArea.setText("Please enter your role...");
            return;
        }

        //this for loop loops the roles array list until the name of the input that was entered matches that of a name of an existing role
        //It ignores cases and finds the role and displays the role name and description as declared earlier in the array
        
        for (Role r : roles) {
            if (r.getName().equalsIgnoreCase(input)) {
                roleDisplayArea.setText(
                        "Role: " + r.getName() +
                        "\n\n" + r.getDescription()
                );
                return;
            }
        }

        //Here if there is something written but it doesnt match that of the available roles then it displays the following message:
        
        roleDisplayArea.setText(
                "The text you have entered does not match that of an available role.\n Please try again..."
        );
    }
}
