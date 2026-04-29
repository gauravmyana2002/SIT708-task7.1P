# Lost and Found Android App

Task 7.1P implementation for SIT708. The app lets users create local lost/found adverts, attach a required image, filter listings by category, view posting timestamps, and remove adverts once an item has been returned.

## Features

- SQLite database storage for all lost/found adverts.
- Lost or Found post type selection.
- Category selection and category filter: Electronics, Pets, Wallets, Keys, Bags, Documents, and Other.
- Required image upload using Android's document picker.
- Date and time stamp for every post.
- Delete/remove action for adverts that are no longer needed.
- Single-activity Java implementation with XML layouts.

## Future Direction Report

Future development of the Lost and Found app could focus on making the service more reliable, searchable, and useful across a larger community. The current version stores posts locally with SQLite, which is appropriate for demonstrating database operations, but a future version could connect to a cloud backend such as Firebase or a REST API so adverts are shared between multiple users and devices. User accounts could be added to allow owners to manage their own listings, update contact details, and mark items as returned without affecting other users' posts.

Search could also be expanded beyond category filtering. Keyword search, date sorting, distance-based filtering, and map integration would help users quickly find relevant items. Location services could suggest nearby suburbs or campus buildings, while still allowing users to edit the location manually for privacy. Image handling could be improved by compressing uploaded images, storing thumbnails, and allowing multiple photos for one listing.

Another useful direction would be safer communication between the finder and owner. Instead of exposing contact information directly, the app could support in-app messaging or masked email notifications. Basic moderation tools could help remove spam, duplicate adverts, or inappropriate content. Push notifications could alert users when a new item matches their saved category, location, or keyword preferences.

Finally, the app could include accessibility and usability improvements such as larger touch targets, clearer empty states, dark mode testing, and support for screen readers. Regular analytics could also show which categories are most active. These changes would turn the prototype into a more complete lost-and-found platform.

## LLM Declaration

ChatGPT/Codex was used to help implement the Android code, SQLite database helper, XML layouts, README text, and future direction report. The generated work should be reviewed, tested on an emulator or device, and explained in the student's own demonstration video.
