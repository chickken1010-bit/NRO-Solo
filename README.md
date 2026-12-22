# NRO Solo

Bản thử nghiệm cá nhân/offline lấy cảm hứng từ gameplay MMORPG 2D kiểu Ngọc Rồng Online.

## Trạng thái hiện tại

- Repository bootstrap; chưa chứa client game upstream.
- Mục tiêu nền tảng: Android APK.
- Mục tiêu chế độ chơi: solo/offline, lưu dữ liệu cục bộ, không yêu cầu tài khoản hay máy chủ multiplayer.
- Cấu hình nhân vật ban đầu nằm tại `config/solo_profile.json`.

## Nguồn tham khảo

Source client đang được thẩm định: https://github.com/DANG-PH/ngoc-rong-online

README upstream mô tả client Java + LibGDX, có module Android, nhưng kiến trúc hiện tại được xây cho multiplayer và backend riêng. Không thể coi source đó là game offline hoàn chỉnh chỉ vì có Android module.

Upstream công bố MIT License. Khi nhập source, phải giữ nguyên copyright/license notice và rà soát riêng giấy phép của assets/thư viện bên thứ ba. Không đưa secrets, token hay thông tin tài khoản vào repository.

## Build

Chưa có source Gradle hoàn chỉnh nên chưa thể build APK ở trạng thái bootstrap này. Quy trình build/test sẽ được bổ sung sau khi nhập và chuyển đổi client.
