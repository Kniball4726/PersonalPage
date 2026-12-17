import { expect, test } from "@playwright/test";

test("registers a user and finds the persisted record in the list", async ({ page }) => {
  const dni = `CI-${Date.now()}`;
  const name = "Maria";
  const surname = "Lopez";

  await page.goto("/");
  await page.getByLabel("Nombre").fill(name);
  await page.getByLabel("Apellido").fill(surname);
  await page.getByLabel("DNI").fill(dni);
  await page.getByLabel("Teléfono").fill("+54 11 5555-1234");
  await page.getByRole("button", { name: "Guardar usuario" }).click();

  await expect(page).toHaveURL(/index\.jsp\?registrado=ok$/);
  await expect(page.getByRole("status")).toContainText("Usuario registrado correctamente.");

  await page.getByRole("link", { name: "Ver usuarios" }).click();
  await expect(page).toHaveURL(/mostrarUsuarios\.jsp$/);
  await expect(page.getByRole("row").filter({ hasText: dni })).toContainText(`${name} ${surname}`);
});

test("requires all registration fields before submitting", async ({ page }) => {
  await page.goto("/");
  const nameField = page.getByLabel("Nombre");

  await page.getByRole("button", { name: "Guardar usuario" }).click();

  await expect(page).toHaveURL(/\/$/);
  await expect(nameField).toBeFocused();
  await expect(nameField).toHaveAttribute("required", "");
});
