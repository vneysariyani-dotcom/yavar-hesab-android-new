یاور حساب - نسخه Native متصل به Apps Script

این نسخه رابط بومی اندروید (Java) دارد و از WebView استفاده نمی‌کند.
امکانات پیاده‌سازی‌شده:
- ورود با نام کاربری و رمز عبور از API فعلی Apps Script
- نگهداری توکن نشست در SharedPreferences
- دریافت داده و سطح دسترسی کاربر از getAppData
- نمایش داشبورد با نام کاربر، وضعیت اتصال و شمارش فهرست کارگران در صورت شناسایی آرایه
- نمایش فهرست کارگران در صورت وجود آرایه کارگران در داده
- تغییر رمز اجباری کارگر در صورت برگشت mustChangePassword
- خروج و تازه‌سازی اطلاعات
- تنظیم آدرس وب‌اپ و کلید API از داخل برنامه

پیش‌نیاز سمت Apps Script:
1) نسخه جدید Code.gs را Deploy کنید: Deploy > Manage deployments > Edit > New version > Deploy.
2) آدرس وب‌اپ پیش‌فرض در برنامه همان آدرسی است که قبلاً ارائه کرده‌اید؛ اگر Deployment جدید دارید، در تنظیمات برنامه جایگزین کنید.
3) اگر doPost در Code.gs مقدار YAVAR_PWA_API_SECRET را اجباری کرده، مقدار یکسان آن را در تنظیمات برنامه وارد کنید. خالی گذاشتن آن فقط وقتی کار می‌کند که سرور secret را اجباری نکرده باشد.
4) doPost باید پاسخ JSON با قالب {"ok":true,"result":...} برگرداند و مسیرهای login، getAppData، logout و changeWorkerPassword را پشتیبانی کند.
5) نام تابع خروجی JSON در Code.gs باید واقعاً تعریف شده باشد؛ در کد قبلی که در گفتگو فرستادید، تعریف yavarPwaJson_ دیده نمی‌شد. اگر وجود ندارد، تابع زیر را اضافه کنید. همچنین اگر تغییر مشخصات مدیر از اپ لازم است، مسیر زیر را در switch مربوط به req.action اضافه کنید:

case 'updateOwnManagerCredentials':
  result = updateOwnManagerCredentials(a[0], a[1], a[2], a[3]);
  break;

function yavarPwaJson_(payload) {
  return ContentService.createTextOutput(JSON.stringify(payload))
    .setMimeType(ContentService.MimeType.JSON);
}

نکته امنیتی: کلید API که داخل APK یا تنظیمات گوشی قرار گیرد قابل استخراج است؛ آن را به‌عنوان راز مطمئن تلقی نکنید. حفاظت اصلی باید با توکن نشست، کنترل دسترسی سمت سرور و محدودیت تلاش ورود انجام شود.

ساخت APK:
- بارگذاری کل پوشه پروژه در مخزن GitHub.
- اجرای GitHub Actions با workflow Build Yavar Hesab APK.
- دریافت artifact با نام yavar-hesab-debug-apk.

این مرحله اتصال ورود و داشبورد را انجام می‌دهد؛ فرم‌های کامل ویرایش حضور و غیاب، محاسبات حقوق، پرداخت‌ها و PDF هنوز به‌صورت Native پیاده‌سازی نشده‌اند و در این نسخه به‌عنوان مرحله بعدی توسعه باقی هستند.
