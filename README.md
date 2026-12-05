# EV Car Launcher

โปรเจกต์ Android Car Launcher สไตล์รถยนต์ไฟฟ้า (EV) พร้อม GitHub Actions สำหรับ Build ไฟล์ `.apk` อัตโนมัติบนคลาวด์

## วิธี Build ไฟล์ APK ผ่าน GitHub (ไม่ต้องลง Android Studio)
1. แตกไฟล์ ZIP นี้
2. สร้าง Repository ใหม่บน GitHub (แบบ Public หรือ Private ก็ได้)
3. อัปโหลดไฟล์ทั้งหมดในโฟลเดอร์นี้ขึ้นไปบน Repository (อย่าลืมอัปโหลดโฟลเดอร์ `.github` ด้วย)
4. ไปที่แท็บ **Actions** บนหน้า GitHub Repository ของคุณ
5. เลือก Workflow ชื่อ **Build Android APK** (หรือกดปุ่ม `Run workflow` ทางขวา)
6. รอประมาณ 2-3 นาที เมื่อขึ้นเครื่องหมายถูกสีเขียว ให้คลิกเข้าไปด้านในแล้วเลื่อนลงมาที่หัวข้อ **Artifacts** เพื่อดาวน์โหลดไฟล์ `EVCarLauncher-debug-apk.zip` (ข้างในมี `app-debug.apk` พร้อมติดตั้ง)
