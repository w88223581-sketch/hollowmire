# Hollowmire: The Whispering Hollow (Fabric 1.21.1)

## วิธีบิลด์
1. ติดตั้ง JDK 21 และ Gradle 8.10+ (หรือเปิดโฟลเดอร์นี้ด้วย IntelliJ IDEA แล้วให้ import Gradle)
2. รัน `gradle wrapper` ครั้งเดียว แล้ว `./gradlew runClient` (ทดสอบ) หรือ `./gradlew build` (ได้ jar ใน build/libs)

## วิธีเล่น
- ทำ **กล่องดนตรีร้าว** (เหล็ก 7 + noteblock + redstone) หรือใช้ `/give @s hollowmire:music_box` คลิกขวาเพื่อเข้า/ออกมิติ Hollow
- ฆ่าวิญญาณหมอก มีโอกาสดรอป **ชิ้นส่วนความทรงจำ** (คลิกขวาเพื่ออ่านความทรงจำ)
- ชิ้นส่วน 2 ชิ้น + ไม้ = **ดาบวิญญาณ**
- ระฆัง + โคมวิญญาณ = **ระฆังไว้อาลัย** ใช้ในมิติ Hollow พร้อมชิ้นส่วน 3 ชิ้น เพื่อเรียกบอส **แม่ผู้โศกเศร้า**
- จัมป์สแกร์: วิญญาณเข้าใกล้ / วาร์ปมาข้างหลัง (คูลดาวน์ 60 วินาทีต่อผู้เล่น)

## ปรับแต่ง
- รูปจัมป์สแกร์: assets/hollowmire/textures/gui/jumpscare.png (512x512) เปลี่ยนเป็นรูปที่น่ากลัวกว่าได้
- สกินผี: textures/entity/wraith.png, mother.png (64x64 ตรง UV ของโมเดลใน WraithModel.java)
- ค่าพลังชีวิต/ความเร็ว: WraithEntity / MotherEntity
