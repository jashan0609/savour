-- Savour Restaurant — Update dish image URLs
-- Run this in NetBeans: Services tab → right-click SavourDB connection → Execute Command
-- All images are from Unsplash (free, no attribution required for display)

UPDATE dishes SET image_url = 'https://images.unsplash.com/photo-1572695157366-5e585ab2b69f?w=400&h=260&fit=crop&auto=format' WHERE dish_name = 'Bruschetta';

UPDATE dishes SET image_url = 'https://images.unsplash.com/photo-1565557623262-b51c2513a641?w=400&h=260&fit=crop&auto=format' WHERE dish_name = 'Garlic Prawns';

UPDATE dishes SET image_url = 'https://images.unsplash.com/photo-1467003909585-2f8a72700288?w=400&h=260&fit=crop&auto=format' WHERE dish_name = 'Grilled Salmon';

UPDATE dishes SET image_url = 'https://images.unsplash.com/photo-1632778149955-e80f8ceca2e8?w=400&h=260&fit=crop&auto=format' WHERE dish_name = 'Chicken Parmesan';

UPDATE dishes SET image_url = 'https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=400&h=260&fit=crop&auto=format' WHERE dish_name = 'Beef Burger';

UPDATE dishes SET image_url = 'https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=400&h=260&fit=crop&auto=format' WHERE dish_name = 'Margherita Pizza';

UPDATE dishes SET image_url = 'https://images.unsplash.com/photo-1551024506-0bccd828d307?w=400&h=260&fit=crop&auto=format' WHERE dish_name = 'Chocolate Fondant';

UPDATE dishes SET image_url = 'https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=400&h=260&fit=crop&auto=format' WHERE dish_name = 'Tiramisu';

UPDATE dishes SET image_url = 'https://images.unsplash.com/photo-1621263764928-df1444c5e859?w=400&h=260&fit=crop&auto=format' WHERE dish_name = 'Fresh Lemonade';

UPDATE dishes SET image_url = 'https://images.unsplash.com/photo-1510707577719-ae7c14805e3a?w=400&h=260&fit=crop&auto=format' WHERE dish_name = 'Espresso';
