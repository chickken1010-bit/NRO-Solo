package com.dang.dragonboy.he_thong;

import com.dang.dragonboy.network.DTO.UserResponse;

/** Online game mode: retain the upstream account, API, map and socket flow. */
public final class SoloMode {
    private static final boolean ENABLED = false;
    private static final String PLAYER_NAME = "Chiến binh";
    private SoloMode() {}
    public static boolean isEnabled() { return ENABLED; }
    public static void bootstrap() {
        UserResponse user = new UserResponse();
        user.id = 1L;
        user.username = "solo";
        user.gameName = PLAYER_NAME;
        user.vang = Long.MAX_VALUE;
        user.ngoc = Long.MAX_VALUE;
        user.sucManh = 40_999_999_999L;
        user.vangNapTuWeb = Long.MAX_VALUE;
        user.ngocNapTuWeb = Long.MAX_VALUE;
        user.x = 100f;
        user.y = 175f;
        user.mapHienTai = "Nhà Gôhan";
        user.daVaoTaiKhoanLanDau = false;
        user.hanhTinh = "traidat";
        user.nhanVat = "Goku";
        user.coDeTu = false;
        com.dang.dragonboy.du_lieu.State_Management.setUserResponse(user);
        com.dang.dragonboy.du_lieu.State_Management.setToken("SOLO_LOCAL");
        com.dang.dragonboy.du_lieu.State_Management.gameSessionId = "SOLO_LOCAL";
    }
}
