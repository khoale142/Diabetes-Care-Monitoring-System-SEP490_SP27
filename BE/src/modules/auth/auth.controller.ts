import { Controller, Get } from '@nestjs/common';
import { AuthService } from './auth.service';

@Controller('auth')
export class AuthController {
  constructor(private readonly authService: AuthService) {}

  // Scaffold only; replace with real authentication when the feature is implemented.
  @Get('status')
  getStatus() {
    return this.authService.getStatus();
  }
}
