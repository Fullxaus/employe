@param java.util.List<crm.employe.dto.EmployeResponse> employees
<!DOCTYPE html>
<html lang="ru">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Сотрудники — CRM</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=DM+Sans:ital,opsz,wght@0,9..40,400;0,9..40,600;0,9..40,700;1,9..40,400&display=swap" rel="stylesheet">
  <style>
    :root {
      --bg: #0f1419;
      --surface: #1a2332;
      --surface2: #243044;
      --text: #e8eef4;
      --muted: #8b9cb3;
      --accent: #3b82f6;
      --accent-hover: #2563eb;
      --danger: #f87171;
      --danger-bg: rgba(248, 113, 113, 0.12);
      --radius: 12px;
      --shadow: 0 20px 50px rgba(0, 0, 0, 0.35);
    }
    * { box-sizing: border-box; }
    body {
      margin: 0;
      min-height: 100vh;
      font-family: "DM Sans", system-ui, sans-serif;
      background: radial-gradient(1200px 600px at 10% -10%, #1e3a5f 0%, transparent 50%),
                  radial-gradient(900px 500px at 100% 0%, #312e81 0%, transparent 45%),
                  var(--bg);
      color: var(--text);
      line-height: 1.5;
    }
    .wrap {
      max-width: 920px;
      margin: 0 auto;
      padding: 2.5rem 1.25rem 4rem;
    }
    header {
      margin-bottom: 2rem;
    }
    header h1 {
      font-size: 1.75rem;
      font-weight: 700;
      letter-spacing: -0.02em;
      margin: 0 0 0.35rem;
    }
    header p {
      margin: 0;
      color: var(--muted);
      font-size: 0.95rem;
    }
    header a {
      color: var(--accent);
      text-decoration: none;
    }
    header a:hover { text-decoration: underline; }
    .card {
      background: var(--surface);
      border-radius: var(--radius);
      padding: 1.5rem 1.75rem;
      margin-bottom: 1.5rem;
      border: 1px solid rgba(255, 255, 255, 0.06);
      box-shadow: var(--shadow);
    }
    .card h2 {
      font-size: 1rem;
      font-weight: 600;
      margin: 0 0 1.25rem;
      color: var(--muted);
      text-transform: uppercase;
      letter-spacing: 0.06em;
    }
    .form-row {
      display: flex;
      flex-wrap: wrap;
      gap: 0.75rem;
      align-items: flex-end;
    }
    input[type="text"],
    input[type="number"] {
      flex: 1 1 160px;
      padding: 0.65rem 0.9rem;
      border-radius: 8px;
      border: 1px solid rgba(255, 255, 255, 0.1);
      background: var(--surface2);
      color: var(--text);
      font: inherit;
    }
    input:focus {
      outline: none;
      border-color: var(--accent);
      box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.25);
    }
    input::placeholder { color: var(--muted); opacity: 0.8; }
    button, .btn {
      padding: 0.65rem 1.1rem;
      border-radius: 8px;
      border: none;
      font: inherit;
      font-weight: 600;
      cursor: pointer;
      transition: background 0.15s, transform 0.1s;
    }
    button:active { transform: scale(0.98); }
    .btn-primary {
      background: var(--accent);
      color: white;
    }
    .btn-primary:hover { background: var(--accent-hover); }
    .btn-ghost {
      background: transparent;
      color: var(--danger);
      border: 1px solid rgba(248, 113, 113, 0.35);
    }
    .btn-ghost:hover { background: var(--danger-bg); }
    table {
      width: 100%;
      border-collapse: collapse;
      font-size: 0.95rem;
    }
    th, td {
      text-align: left;
      padding: 0.85rem 0.75rem;
      border-bottom: 1px solid rgba(255, 255, 255, 0.06);
    }
    th {
      color: var(--muted);
      font-weight: 600;
      font-size: 0.75rem;
      text-transform: uppercase;
      letter-spacing: 0.05em;
    }
    tr:last-child td { border-bottom: none; }
    tr:hover td { background: rgba(255, 255, 255, 0.02); }
    .salary { font-variant-numeric: tabular-nums; font-weight: 600; }
    .actions { display: flex; flex-wrap: wrap; gap: 0.5rem; align-items: center; }
    .salary-form { display: flex; gap: 0.4rem; align-items: center; flex-wrap: wrap; }
    .salary-form input[type="number"] {
      width: 110px;
      flex: 0 0 auto;
      padding: 0.45rem 0.6rem;
    }
    .salary-form button { padding: 0.45rem 0.75rem; font-size: 0.85rem; }
    .empty {
      text-align: center;
      padding: 2.5rem 1rem;
      color: var(--muted);
    }
    footer {
      margin-top: 2rem;
      text-align: center;
      font-size: 0.8rem;
      color: var(--muted);
    }
  </style>
</head>
<body>
<div class="wrap">
  <header>
    <h1>Сотрудники</h1>
    <p>Управление списком и зарплатами. JSON API: <a href="/api/employees">/api/employees</a> · <a href="/swagger-ui.html">Swagger</a></p>
  </header>

  <section class="card">
    <h2>Новый сотрудник</h2>
    <form method="post" action="/employees" class="form-row">
      <input type="text" name="name" placeholder="ФИО" required maxlength="100" autocomplete="name">
      <input type="number" name="salary" placeholder="Зарплата" min="0" step="1" required>
      <button type="submit" class="btn-primary">Добавить</button>
    </form>
  </section>

  <section class="card">
    <h2>Список</h2>
    @if(employees.isEmpty())
      <div class="empty">Пока нет записей — добавьте первого сотрудника выше.</div>
    @else
      <table>
        <thead>
          <tr>
            <th>Имя</th>
            <th>Зарплата</th>
            <th>Действия</th>
          </tr>
        </thead>
        <tbody>
          @for(crm.employe.dto.EmployeResponse employee : employees)
            <tr>
              <td>${employee.name()}</td>
              <td class="salary">${employee.salary().toPlainString()} ₽</td>
              <td>
                <div class="actions">
                  <form method="post" action="/employees/${employee.id().toString()}/salary" class="salary-form">
                    <input type="number" name="salary" min="0" step="1" value="${employee.salary().toPlainString()}" required>
                    <button type="submit" class="btn-primary">OK</button>
                  </form>
                  <form method="post" action="/employees/${employee.id().toString()}/delete" onsubmit="return confirm('Удалить этого сотрудника?');">
                    <button type="submit" class="btn-ghost">Удалить</button>
                  </form>
                </div>
              </td>
            </tr>
          @endfor
        </tbody>
      </table>
    @endif
  </section>

  <footer>CRM employe · локальный интерфейс</footer>
</div>
</body>
</html>
