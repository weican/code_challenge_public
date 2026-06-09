package LeetCode.HashMap;

import java.util.HashSet;

public class UniqueEmailAddresses929 {

    public int numUniqueEmails(String[] emails) {
        HashSet<String> set = new HashSet<>();

        for(String email : emails) {
            StringBuilder sb = new StringBuilder();
            String[] s = email.split("@");

            String tmp[] = s[0].split("\\+");
            tmp[0] = tmp[0].replace(".", "");
            sb.append(tmp[0] + "@" + s[1]);
//            System.out.println(sb);
            set.add(sb.toString());
        }

        return set.size();
    }
}
