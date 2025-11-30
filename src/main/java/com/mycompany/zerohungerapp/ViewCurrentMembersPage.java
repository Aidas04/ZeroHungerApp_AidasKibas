/*This section is dedicated to allow the user to see the members of the ZERO HUNGER organisation and their details*/

package com.mycompany.zerohungerapp;

//Imported utilities 

import javax.swing.*;
import java.awt.*;

//JFrame window for a GUI

public class ViewCurrentMembersPage extends JFrame {

    //Declaring a text area where all the members will show
    
    private JTextArea membersDisplayArea;
    
    //Creating the goBackToHome function to be called 
    
    private void goBackToHome() {
            new BecomeMemberSection().setVisible(true);
            dispose();
        }

    //Adjusting the GUI window by size, location, and title
    
    public ViewCurrentMembersPage() {
        setTitle("Current Members");
        setSize(500, 500);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Here the JLabel for the title is created and is centered with a font size of 20
        
        JLabel title = new JLabel("View Current Members", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(20f));

        // This is the code for the display area of the members that adjusts font size and makes it scrollable if theres too much text
        
        membersDisplayArea = new JTextArea();
        membersDisplayArea.setEditable(false);
        membersDisplayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(membersDisplayArea);

        // Declaring buttons for specific tasks (load the members and go back buttons)
        
        JButton loadBtn = new JButton("Load Members");
        JButton backBtn = new JButton("Go Back");

        //This is the function that is called when the load button is clicked
        
        loadBtn.addActionListener(e -> {
    membersDisplayArea.setText("");

    //If the member database is empty (nobody filled in the form) then the following message will show
    if (MemberDatabase.getMembers().isEmpty()) {
        membersDisplayArea.setText("There are currently no active members...");
        return;
    }

    //But if there are members, loop the memberDatabase and find all the information of active members and display them in the display area
    
    for (Member m : MemberDatabase.getMembers()) {
        membersDisplayArea.append(m.toString() + "\n\n--------------------\n\n");
    }
});
        
        //Same code as before to close the current window using x and not the whole app - Nerijus Kmitas
        
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void
                    windowClosing(java.awt.event.WindowEvent e) {
                        goBackToHome();
                    }
        });


        //Back button that allows me to go back one page when clicked
        
        backBtn.addActionListener(e -> {
            dispose();
            new BecomeMemberSection().setVisible(true);
        });

        //Creating a panel where both the load and go back button will sit
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(loadBtn);
        buttonPanel.add(backBtn);

        //Here the code lays out where what part of the GUI is - NORTH is top of screen, CENTER is center, and SOUTH is bottom
        
        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}

