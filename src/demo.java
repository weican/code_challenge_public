import java.util.ArrayList;
import java.util.List;

public class demo {

    List<Important> hightlights = new ArrayList<>();

    enum Tag {
        // fill in with necessary details -- COMPLETING THIS IS OPTIONAL, BUT BONUS IF YOU USE THIS CORRECTLY!
        EXCEPTION,
        ERROR,
        RESULT
    }

    class Important  {
        String details;
        Tag tag;

        public Important(String details, Tag tag) {
            this.details = details;
            this.tag = tag;
        }

        public String getDetails() {
            return details;
        }

        public void setDetails(String details) {
            this.details = details;
        }

        public Tag getTag() {
            return tag;
        }

        public void setTag(Tag tag) {
            this.tag = tag;
        }
    }


    public demo(String log) {
        String[] lines = log.split("\n");

        for(String line : lines) {

            String[] details = line.trim().split("-");
            String[] messages = (details[1]).trim().split(":");
            String tagString = messages[0].trim();
            Tag tag;
            try {
                tag = Tag.valueOf(tagString);
            } catch(Exception e) {
                continue;
            }
            switch (tag) {
                case ERROR:
                    hightlights.add(new Important(line, tag));
                    break;
                case EXCEPTION:
                    hightlights.add(new Important(line, tag));
                    break;
                case RESULT:
                    hightlights.add(new Important(line, tag));
                    break;
                    default:
                        break;
            }
        }

    }


}
