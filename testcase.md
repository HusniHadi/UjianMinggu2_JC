# Test Cases - Login Functionality (Swag Labs)

---

## Test Case 4: Login Gagal - Kredensial Kosong
**Test Case ID:** TC-LOGIN-004  
**Judul:** Login gagal dengan username dan password kosong  
**Skenario:** Pengguna tidak memasukkan username dan password, kemudian menekan tombol login.

### Langkah Uji:
1. Buka browser dan navigasi ke `https://www.saucedemo.com/`
2. Biarkan kolom **username** kosong.
3. Biarkan kolom **password** kosong.
4. Klik tombol **Login**.

### Hasil yang Diharapkan:
- Pengguna gagal login.
- Muncul pesan error: **"Epic sadface: Username is required"**

---

## Test Case 5: Login Gagal - Hanya Username
**Test Case ID:** TC-LOGIN-005  
**Judul:** Login gagal dengan password kosong  
**Skenario:** Pengguna memasukkan username saja tanpa password, kemudian menekan tombol login.

### Langkah Uji:
1. Buka browser dan navigasi ke `https://www.saucedemo.com/`
2. Masukkan `standard_user` pada kolom **username**.
3. Biarkan kolom **password** kosong.
4. Klik tombol **Login**.

### Hasil yang Diharapkan:
- Pengguna gagal login.
- Muncul pesan error: **"Epic sadface: Password is required"**

---
