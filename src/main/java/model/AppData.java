
package model;

import java.util.ArrayList;

public class AppData {

    public static final EventMarketingOfficer officer =
            new EventMarketingOfficer(1, "Event Marketing Officer");

    public static final ArrayList<Staff> staffMembers =
            new ArrayList<>();

    static {
        staffMembers.add(new Staff(101, "Staff 1"));
        staffMembers.add(new Staff(102, "Staff 2"));
        staffMembers.add(new Staff(103, "Staff 3"));
    }

    public static Staff getStaffById(int staffId) {
        for (Staff staff : staffMembers) {
            if (staff.getStaffId() == staffId) {
                return staff;
            }
        }
        return null;
    }
}
