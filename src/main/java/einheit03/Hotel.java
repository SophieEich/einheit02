package einheit03;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hotel {

    private int    id;
    private String category;   // z.B. "*", "***", "****"
    private String name;
    private String owner;
    private String contact;
    private String address;
    private String city;
    private String cityCode;   // can have leading zeros
    private String phone;      // not a number to calculate with & leading zeros
    private int    noRooms;
    private int    noBeds;
}