import db from "./database/database.js";
import jwt from "jsonwebtoken";
import crypto from "node:crypto";
import nodemailer from "nodemailer";
import dotenv from "dotenv";
dotenv.config();

/* ====== Control in database ====== */
async function query(query, argument)
{
    let [rows] = await db.query(query, [argument]);
    return rows;
}

/* ====== Check for user data ====== */
function CheckData(email = "", password = "")
{

    if (email == "" || password == "") {
        return { status: 401, message: "The email or passowrd not right" };
    }

    if (email.includes("@") && email.includes("."))
    {
        return { status: 200, message: "This email is right" };
    } else {
        return { status: 401, message: "Please write right email (example: ahmed@example.com)" };
    }
}

/* ====== Create JWT ====== */
function JWT(secret_key, user)
{
    let jwt_toket = jwt.sign(user, secret_key, {
        expiresIn: "1h"
    });

    return jwt_toket;
}

/* ====== Send email ====== */
async function SendEmail(userEmail, subject, text)
{
    let transport = nodemailer.createTransport({
        service: "gmail",
        auth: {
            user: process.env.EMAIL,
            pass: process.env.EMAIL_PASSWORD
        }
    });
    
    await transport.sendMail({
        from: process.env.EMAIL,
        to: userEmail,
        subject: subject,
        html: text
    });
}

/* ====== OTP Generator ====== */
function otpGenerator()
{
    let otp = crypto.randomInt(100000, 999999).toString();
    return otp;
}

/* ====== Send OTP ====== */
async function SendOTP(otp, username)
{
    await SendEmail("omarawan724@gmail.com", "test", `<!DOCTYPE html>
    <html lang="ar" dir="rtl">
    <head>
        <meta charset="UTF-8">
        <title>Verification Code</title>
    </head>
    
    <body style="margin:0; padding:0; background:#f4f4f4; font-family:Arial, sans-serif; text-align: center; display: flex; flex-direction: column; justify-content: center; align-items: center;">
    
    <table width="100%" cellpadding="0" cellspacing="0">
        <tr>
            <td align="center" style="padding:40px 0;">
    
                <table width="500" cellpadding="0" cellspacing="0" 
                       style="background:#ffffff; border-radius:12px; overflow:hidden;">
    
                    <tr>
                        <td style="background:#111827; padding:25px; text-align:center;">
                            <h1 style="color:white; margin:0;">
                                Your App Name 🔐
                            </h1>
                        </td>
                    </tr>
    
                    <tr>
                        <td style="padding:30px; text-align:center;">
    
                            <h2 style="color:#111827;">
                                مرحبا بك ${username}
                            </h2>
    
                            <p style="color:#555; font-size:16px;">
                                استخدم الرمز التالي لإكمال عملية التحقق:
                            </p>
    
    
                            <div style="
                                margin:25px auto;
                                background:#f3f4f6;
                                width:200px;
                                padding:15px;
                                border-radius:10px;
                                font-size:32px;
                                font-weight:bold;
                                letter-spacing:8px;
                                color:#2563eb;
                            ">
                                ${otp}
                            </div>
    
    
                            <p style="color:#777; font-size:14px;">
                                هذا الرمز صالح لمدة 5 دقائق فقط.
                            </p>
    
                            <p style="color:#777; font-size:14px;">
                                إذا لم تطلب هذا الرمز، تجاهل هذه الرسالة.
                            </p>
    
                        </td>
                    </tr>
    
    
                    <tr>
                        <td style="
                            background:#f9fafb;
                            padding:15px;
                            text-align:center;
                            color:#999;
                            font-size:12px;
                        ">
                            © 2026 Your App Name. All rights reserved.
                        </td>
                    </tr>
    
                </table>
    
            </td>
        </tr>
    </table>
    
    </body>
    </html>`);
}

export { query, CheckData, JWT, SendEmail, otpGenerator, SendOTP };