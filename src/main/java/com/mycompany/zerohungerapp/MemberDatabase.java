/*A class dedicated to storing the information from the BecomeMemberPage form*/

package com.mycompany.zerohungerapp;

//Import ArrayList utility

import java.util.ArrayList;

public class MemberDatabase {

    //Declaring an array list for users that have filled out the form and storing them here in the array list
    
    private static ArrayList<Member> members = new ArrayList<>();

    //adds a member to the members array list
    
    public static void addMember(Member member) {
        members.add(member);
    }

    //This returns the full array list of members when it is called in the viewCurrentMembersPage
    
    public static ArrayList<Member> getMembers() {
        return members;
    }
}
