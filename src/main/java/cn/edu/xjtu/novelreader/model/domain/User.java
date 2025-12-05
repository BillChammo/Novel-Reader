package cn.edu.xjtu.novelreader.model.domain;

import lombok.*;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class User {
    private int userId;
    private String userName;
    private String userPassword;
    private UserGender userGender = UserGender.UNKNOWN;
    private int age = 0;
    private int userRoleId;

    public enum UserGender {
        MALE(1, "男"),
        FEMALE(2, "女"),
        UNKNOWN(-1, "未知");

        @Getter
        private final int code;
        @Getter
        private final String des;

        UserGender(int code, String des) {
            this.code = code;
            this.des = des;
        }

        public static UserGender fromCode(int code) {
            for (UserGender status : values()) {
                if (status.code == code) {
                    return status;
                }
            }
            return null;
        }

        public static UserGender fromDes(String des) {
            try {
                return UserGender.valueOf(des.toUpperCase());
            } catch (IllegalArgumentException e) {
                return null;
            }
        }
    }

    public User(String userName, String userPassword) {
        this.userName = userName;
        this.userPassword = userPassword;
    }
}
