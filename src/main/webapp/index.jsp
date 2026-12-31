```jsp
<!DOCTYPE html>
<html>
<head>
    <title>SK-FitZone - Gym Management System</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background: #f4f6f9;
            color: #222;
        }

        header {
            background: #172554;
            color: white;
            padding: 22px 8%;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        header h1 {
            font-size: 26px;
        }

        header span {
            color: #93c5fd;
        }

        .hero {
            padding: 65px 8%;
            background: linear-gradient(120deg, #172554, #2563eb);
            color: white;
        }

        .hero h2 {
            font-size: 38px;
            margin-bottom: 15px;
        }

        .hero p {
            font-size: 17px;
            margin-bottom: 25px;
            color: #dbeafe;
        }

        .btn {
            display: inline-block;
            background: #f97316;
            color: white;
            padding: 13px 24px;
            text-decoration: none;
            border-radius: 6px;
            font-weight: bold;
        }

        .container {
            padding: 40px 8%;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(210px, 1fr));
            gap: 20px;
            margin-top: 25px;
        }

        .card {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.07);
        }

        .card h3 {
            color: #64748b;
            font-size: 16px;
            margin-bottom: 12px;
        }

        .card p {
            font-size: 25px;
            font-weight: bold;
            color: #172554;
        }

        footer {
            text-align: center;
            padding: 20px;
            color: #64748b;
        }
    </style>
</head>

<body>

<header>
    <h1>SKS-Fit<span>Zone</span></h1>
    <p>Gym Management System</p>
</header>

<section class="hero">
    <h2>Manage Your Gym Smarter</h2>
    <p>Manage members, memberships, payments and daily attendance in one place.</p>
    <a href="dashboard" class="btn">Open Dashboard</a>
</section>

<section class="container">
    <h2>Gym Management Features</h2>

    <div class="cards">
        <div class="card">
            <h3>Members</h3>
            <p>Member Management</p>
        </div>

        <div class="card">
            <h3>Membership Plans</h3>
            <p>Flexible Plans</p>
        </div>

        <div class="card">
            <h3>Payments</h3>
            <p>Payment Tracking</p>
        </div>

        <div class="card">
            <h3>Attendance</h3>
            <p>Daily Records</p>
        </div>
    </div>
</section>

<footer>
    FitZone Gym Management System | Powered by Java & Maven
</footer>

</body>
</html>
```