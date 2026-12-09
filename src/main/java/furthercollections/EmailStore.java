package furthercollections;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class EmailStore {

    private final Set<String> emailAddresses = new HashSet<>();

    public boolean addEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return emailAddresses.add(email);
    }

    public boolean hasEmail(String email) {
        return emailAddresses.contains(email);
    }

    public Set<String> getEmailAddresses() {
        return Collections.unmodifiableSet(emailAddresses);
    }

    public void displayEmails() {
        System.out.println("\nStored email addresses :\n----------------------\n");

        for (String email : emailAddresses) {
            System.out.println(email);
        }
    }
}
