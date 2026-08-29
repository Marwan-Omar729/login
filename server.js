/* ====== Import Libraries and functions */
import dotenv from "dotenv";
import express from "express";
import { rateLimit } from "express-rate-limit";
import helmet from "helmet";
import { query, CheckData, JWT, SendOTP, otpGenerator } from "./core/utils.js";
import argon2 from "argon2";
import cookieParser from "cookie-parser"
dotenv.config();

const app = express();
const limiter = rateLimit({
    windowMs: 60 * 1000,
    max: 5,
    message: {
        error: "429 To many Requests, try again later"
    }
});
let otp = "";
let data = [];
const validatedLogin = (req, res, next) => {

    let { userEmail, password } = req.body;
    let { status, message } = CheckData(userEmail, password);

    if (status == 401)
    {
        res.send(message);
        return null;
    }

    next();
};

/* ====== Midlleware ====== */
app.use(express.json());
app.use(helmet());
app.use(limiter);
app.use(cookieParser());


/* ===== Login route ===== */
app.post("/login", validatedLogin,async (req, res) => {
    let { userEmail, password } = req.body;

    data = await query("SELECT * FROM users WHERE email=?", userEmail);
    let hash_password = "";
    let isHash = "";    
    if (!data || data == [] || data == "")
    {
        res.send("This user is not found");
        return null;
    } else {
        hash_password = data[0].password;
    }
    
    if (hash_password && !hash_password == "")
    {
        isHash = await argon2.verify(hash_password, password);
    } else {
        res.send("The email or passowrd not right");
        return null;
    }

    if (isHash && isHash == true)
    {
        otp = otpGenerator();
        await SendOTP(otp, data[0].name);
        res.send("The otp is sent");

    } else {
        res.send("The emial or password not right");
    }

});

app.post("/checkEmail", (req, res) => {

    let { userOTP } = req.body;

    if (userOTP && userOTP !== "")
    {
        if (userOTP == otp)
        {
            let jwt = JWT(process.env.SECRET_KEY, data[0]);

            res.cookie("token", jwt, {
                httpOnly: true,
                secure: false,
                sameSite: "lax",
                maxAge: 60 * 60 * 1000
            });

            res.json({ message: "Loggen in" });
        } else {
            res.send("This OTP not true");
        }
    } else {
        res.send("This OTP is not a value");
    }

});

app.listen(process.env.SERVER_PORT, () => console.log(`server is running in http://localhost:${process.env.SERVER_PORT}`));